<template>
  <BasicModal
    v-bind="$attrs"
    @register="registerModal"
    destroyOnClose
    title="上传视频"
    :maskClosable="false"
    @ok="handleSubmit"
    :okButtonProps="{ disabled: readyToSubmit }"
    :okText="okText"
  >
    <BasicForm @register="registerForm">
      <template #videos="{ model, field }">
        <JUpload
          v-model:value="model[field]"
          file-type="all"
          :showUploadList="false"
          :return-url="false"
          :before-upload="beforeUpload"
          :data="{ custom: '1' }"
        >
        </JUpload>
        <div style="color: #e30; font-size: 12px">
          特别重要：按照“剧目名 -
          对应剧集数”格式命名文件，中间-的前后都需要有一个空格，（如：“我的中国梦 -
          第1集”）
        </div>
        <div style="color: #999; font-size: 12px">
          单个文件大小不超过500MB,格式仅支持MP4；
        </div>
      </template>
    </BasicForm>
    <BasicTable @register="registerTable">
      <template #progress="{ record }">
        <a-progress :percent="100" v-if="record.videoUrl" />
        <a-progress :percent="record.progress" v-else />
      </template>
      <!--操作栏-->
      <template #action="{ record }">
        <TableAction :actions="getTableAction(record)" />
      </template>
      <template #tableTitle>
        <a-button
          type="primary"
          preIcon="ant-design:upload-outlined"
          @click="bxUploadFile"
          v-if="uploadBtnShow"
          >确定上传</a-button
        >
      </template>
    </BasicTable>
  </BasicModal>
  <DramaTableModel
    @success="handleChoiceConfirm"
    @register="registerChoiceModal"
    width="45%"
  ></DramaTableModel>
</template>
<script lang="ts" name="film-video-scope" setup>
import { ref } from "vue";
import { BasicModal, useModalInner, useModal } from "/src/components/Modal";
import { BasicForm, useForm } from "/src/components/Form";
import { ActionItem, BasicTable, TableAction } from "/@/components/Table";
import { formSchema, upfileColumns } from "../category.data";
import { seriesSave, seriesEdit, storage, seriesByForeignKey } from "../category.api";
import { useMessage } from "/@/hooks/web/useMessage";
import { useListPage } from "/@/hooks/system/useListPage";
import JUpload from "/@/components/Form/src/jeecg/components/JUpload/JUpload.vue";
import DramaTableModel from "./DramaTableModal.vue";
import { uploadObject } from "../alioss";

// 获取emit
const emit = defineEmits(["register", "success"]);
const { createMessage } = useMessage();
const isUpdate = ref(false);
const readyToSubmit = ref(true);
const okText = ref("等待上传");
const upFileList = ref([]);
const uploadBtnShow = ref(false);
const tempFiles = ref([]);

const [registerChoiceModal, { openModal: openChoiceTableModal }] = useModal();
//表单配置
const [registerForm, { resetFields, setFieldsValue, validate }] = useForm({
  schemas: formSchema,
  showActionButtonGroup: false,
  labelCol: {
    xs: { span: 24 },
    sm: { span: 4 },
  },
  wrapperCol: {
    xs: { span: 24 },
    sm: { span: 16 },
  },
});

//表单赋值
const [registerModal, { setModalProps, closeModal }] = useModalInner(async (data) => {
  //重置表单
  await resetFields();
  setModalProps({ confirmLoading: false, minHeight: 80 });
  if (data?.record) {
    //表单赋值
    await setFieldsValue({
      ...data.record,
    });
  }
});

function beforeUpload(_, fileList) {
  tempFiles.value = fileList;
  upFileList.value = [];
  // 因为特么的fileList不能修改，会导致表格状态不变，找这个问题找了3天了，骂隔壁
  fileList.forEach((item) => {
    upFileList.value.push({
      uploadStatus: "等待上传",
      uid: item.uid,
      lastModified: item.lastModified,
      lastModifiedDate: item.lastModifiedDate,
      name: item.name,
      size: item.size,
      type: item.type,
      url: "",
    });
  });
  setTableData(upFileList.value);
  uploadBtnShow.value = true;

  return false;
}

function bxUploadFile() {
  uploadBtnShow.value = false;
  // 检查命名
  const nameUnRule = upFileList.value.find((item) => {
    let tmp = item.name.split("-");
    if (
      !tmp[0] ||
      !tmp[0].trimEnd().slice(-1) === " " ||
      !tmp[1] ||
      !tmp[1].startsWith(" ")
    ) {
      return item;
    }
  });
  if (nameUnRule) {
    createMessage.error("命名不符合要求");
    return;
  }

  storage().then((ossConfig) => {
    upFileList.value.forEach(async (item, k) => {
      if (item.uploadStatus === "等待上传") {
        item["uploadStatus"] = "上传中";
        updateTableDataRecord(item["uid"], item);
        const file = tempFiles.value.find((x) => x.uid === item.uid);
        const timestamp = new Date().getTime();
        const tmpFile = file.name.split(".");
        const res = await uploadObject(
          `/temp/${tmpFile[0]}_${timestamp}.${tmpFile[1]}`,
          file,
          (p) => {
            item["progress"] = (p * 100).toFixed(2);
          },
          ossConfig
        );
        item["uploadStatus"] = "已上传";
        item["url"] = res;
      }
      if (k === upFileList.value.length - 1) {
        readyToSubmit.value = false;
        okText.value = "确定提交";
      }
    });
  });
}

// 上传表格设置
const { tableContext } = useListPage({
  designScope: "film-video-scope",
  tableProps: {
    showTableSetting: false,
    useSearchForm: false,
    columns: upfileColumns,
    size: "small",
    rowKey: "uid",
    actionColumn: {
      width: 120,
    },
  },
});
// BasicTable绑定注册
const [registerTable, { setTableData, updateTableDataRecord }] = tableContext;

async function handleDelete(record) {
  const idx = upFileList.value.findIndex((item) => item["uid"] === record.uid);
  if (idx >= 0) {
    upFileList.value.splice(idx, 1);
  }
}
/**
 * 操作栏
 */
function getTableAction(record): ActionItem[] {
  return [
    {
      label: "删除",
      onClick: handleDelete.bind(null, record),
    },
  ];
}

async function handleChoiceConfirm(data) {
  //重置表单
  await resetFields();
  if (data) {
    //表单赋值
    await setFieldsValue({
      ...data,
      cover: data.dramaPoster,
    });

    const params = { belongId: data.id };
    const res = await seriesByForeignKey(params);
    setTableData(res);
    isUpdate.value = true;
  }
}

//表单提交事件
async function handleSubmit() {
  try {
    const videoObj = upFileList.value;
    setFieldsValue({ videos: videoObj });
    let values = await validate();
    const videos = [];
    upFileList.value.forEach((item) => {
      videos.push({
        videoName: item.name,
        link: item.url,
        cover: values.cover,
        size: item.size,
      });
    });
    values["videos"] = videos;
    setModalProps({ confirmLoading: true });
    //提交表单
    await seriesSave(values);
    //关闭弹窗
    closeModal();
    //刷新列表(isUpdate:是否编辑;values:表单信息;expandedArr:展开的节点信息)
    emit("success");
  } finally {
    setModalProps({ confirmLoading: false });
  }
}
</script>
