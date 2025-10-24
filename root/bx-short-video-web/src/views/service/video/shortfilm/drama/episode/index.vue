<template>
  <div>
    <!--引用表格-->
    <a-spin :spinning="loading">
      <BasicTable
        @register="registerTable"
        @fetch-success="onFetchSuccess"
        @edit-change="onEditChange"
      >
        <template #tableTitle>
          <a-button
            type="primary"
            preIcon="ant-design:retweet-outlined"
            @click="handleSeriesSync"
            >上传媒资
          </a-button>
          <a-button
            type="primary"
            preIcon="ant-design:retweet-outlined"
            @click="openReplaceFormModal"
            >替换剧集
          </a-button>
          <!-- <a-tooltip
          placement="top"
          title="替换审核需要指定一个已审核过的被替换剧集以及对应的未审核过的替换剧集"
        >
          <Icon icon="ant-design:question-circle-filled"></Icon>
        </a-tooltip> -->
        </template>
        <!--插槽:图片-->
        <template #img="{ text }">
          <TableImg
            :size="60"
            style="overflow: hidden"
            :simpleShow="true"
            :imgList="[text]"
          />
        </template>
        <!--操作栏-->
        <template #action="{ record, column }">
          <TableAction :actions="getTableAction(record, column)" />
        </template>
      </BasicTable>
    </a-spin>
    <!--字典弹窗-->
    <ReplaceModal @register="registerModal" width="50%" @success="handleSuccess" />
    <ReplaceAuditModal @register="registerReplaceAuditModal" width="50%" @success="" />
  </div>
</template>

<script lang="ts" name="drama-series" setup>
//ts语法
import { ref } from "vue";
import { BasicTable, TableAction, TableImg } from "/src/components/Table";
import ReplaceModal from "./components/ReplaceModal.vue";
import ReplaceAuditModal from "./components/ReplaceAuditModal.vue";
import { useModal } from "/src/components/Modal";
import { columns, searchFormSchema } from "./category.data";
import {
  listByForeignKey,
  saveOrUpdateDict,
  synchronous,
  replaceOptions,
} from "./category.api";
import { useRouter } from "vue-router";
import { cloneDeep } from "lodash-es";
import { useListPage } from "/@/hooks/system/useListPage";
import { useMessage } from "/@/hooks/web/useMessage";

const router = useRouter();
const formId = router.currentRoute.value.query.id;
const dramaId = router.currentRoute.value.query.dramaId;
const auditingStatus = router.currentRoute.value.query.auditingStatus;
const currentEditKeyRef = ref("");
const { createMessage: msg } = useMessage();
const loading = ref(false);

//字典model
const [registerModal, { openModal }] = useModal();
const [registerReplaceAuditModal, { openModal: openReplaceAuditModal }] = useModal();
// 列表页面公共参数、方法
const { tableContext } = useListPage({
  designScope: "drama-series",
  tableProps: {
    columns: columns,
    showTableSetting: false,
    api: listByForeignKey,
    beforeFetch: (v) => {
      v["id"] = formId;
    },
    actionColumn: {
      width: 250,
    },
    formConfig: {
      schemas: searchFormSchema,
    },
    isTreeTable: false,
  },
});

//注册table数据
const [registerTable, { reload, updateTableDataRecord }] = tableContext;

/**
 * 成功回调
 */
async function handleSuccess({ isUpdate, values }) {
  if (isUpdate) {
    //编辑回调
    updateTableDataRecord(values.id, values);
  } else {
    if (!values["pid"]) {
      //新增根节点
      reload();
    }
  }
}

/**
 * 接口请求成功后回调
 */
function onFetchSuccess(result) {
  console.log("dramaId=", dramaId);
  console.log("result=", result);
}

async function handleChangeDramaStatus(result) {
  const data = { id: result.id };
  if (result.dramaStatus === "0") {
    data["dramaStatus"] = "1";
  } else {
    data["dramaStatus"] = "0";
  }
  await saveOrUpdateDict(data, true);
  await reload();
}

async function handleReplace(record) {
  replaceOptions({ videoName: record.name }).then((res) => {
    openModal(true, { record: { newInfo: res, oldSeriesId: record.id } });
  });
}

function handleCancel(record) {
  currentEditKeyRef.value = "";
  record.onEdit?.(false, false);
}

function handleSeriesSync() {
  loading.value = true;
  synchronous([formId]).finally(() => {
    loading.value = false;
  });
}

/**
 * 编辑事件
 */
async function handleEdit(record) {
  currentEditKeyRef.value = record.key;
  record.onEdit?.(true);
}

async function handleSave(record: EditRecordRow) {
  // 校验
  msg.loading({ content: "正在保存...", duration: 0, key: "saving" });
  const valid = await record.onValid?.();
  if (valid) {
    try {
      const data = cloneDeep(record.editValueRefs);
      data["id"] = record.id;
      await saveOrUpdateDict(data, true);
      const pass = await record.onEdit?.(false, true);
      if (pass) {
        currentEditKeyRef.value = "";
      }
      msg.success({ content: "数据已保存", key: "saving" });
    } catch (error) {
      msg.error({ content: "保存失败", key: "saving" });
    }
  } else {
    msg.error({ content: "请填写正确的数据", key: "saving" });
  }
}

/**
 * 打开替换审核弹窗
 */
function openReplaceFormModal() {
  openReplaceAuditModal(true, { id: formId, dramaId: dramaId });
}

function onEditChange({ column, value, record }) {
  // 本例
  if (column.dataIndex === "id") {
    record.editValueRefs.name4.value = `${value}`;
  }
}
/**
 * 操作栏
 */
function getTableAction(record, column) {
  if (!record.editable) {
    return [
      {
        label: "编辑",
        disabled: currentEditKeyRef.value
          ? currentEditKeyRef.value !== record.key
          : false,
        onClick: handleEdit.bind(null, record),
      },
      {
        label: "上架",
        ifShow: record.dramaStatus == "0",
        onClick: handleChangeDramaStatus.bind(null, record),
      },
      {
        label: "下架",
        ifShow: record.dramaStatus == "1",
        onClick: handleChangeDramaStatus.bind(null, record),
      },
      {
        label: "替换本地剧集",
        // ifShow: record.auditingStatus == "2",
        onClick: handleReplace.bind(null, record),
      },
      {
        label: "替换剧集",
        ifShow: record.auditingStatus == "2",
        onClick: handleReplace.bind(null, record),
      },
    ];
  }
  return [
    {
      label: "保存",
      onClick: handleSave.bind(null, record, column),
    },
    {
      label: "取消",
      popConfirm: {
        title: "是否取消编辑",
        confirm: handleCancel.bind(null, record, column),
      },
    },
  ];
}
</script>

<style scoped></style>
