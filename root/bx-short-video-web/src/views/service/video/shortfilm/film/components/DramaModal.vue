<template>
  <BasicModal
    v-bind="$attrs"
    @register="registerModal"
    destroyOnClose
    title="创建剧目"
    :maskClosable="false"
    @ok="handleSubmit"
  >
    <BasicForm @register="registerForm">
      <template #baseVideoPoster="{ model, field }">
        <JUpload
          :max-count="1"
          v-model:value="model[field]"
          file-type="image"
          :data="{ custom: '1' }"
        ></JUpload>
        <div style="color: #999; font-size: 12px">
          1、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB
        </div>
        <div style="color: #999; font-size: 12px">
          2、建议上传宽高为800*800,比例为1:1的图片最佳
        </div>
      </template>
      <template #actorInfo>
        <div
          style="height: 100px; display: flex; margin-bottom: 10px"
          v-for="(item, k) in actorList"
          :key="'actor-' + k"
        >
          <div>
            <JUpload
              :max-count="1"
              text="演员照片"
              v-model:value="item['actorAvatar']"
              file-type="image"
              :data="{ custom: '1' }"
            ></JUpload>
          </div>
          <div style="flex-grow: 0.8">
            <div style="display: flex">
              <a-input
                v-model:value="item['actorName']"
                placeholder="输入演员姓名"
                style="border: 1px solid #eee"
              />
              <a-input
                v-model:value="item['actorRole']"
                placeholder="输入扮演角色"
                style="border: 1px solid #eee; margin-left: 10px"
              />
              <a-button
                v-if="actorList.length > 2 && actorList[k].actorName === ''"
                type="text"
                style="float: right; color: rgb(250, 158, 97)"
                @click="removeItem(k)"
              >
                <Icon icon="ant-design:delete-filled"></Icon>
              </a-button>
            </div>
            <div style="margin-top: 4px">
              <InputTextArea
                v-model:value="item['actorIntroduce']"
                placeholder="输入演员简介"
                :autosize="{ minRows: 3 }"
                style="border: 1px solid #eee"
              />
            </div>
          </div>
        </div>
        <a-button type="text" style="margin-top: 10px" @click="appendFormItem">
          <Icon icon="ant-design:plus-outlined"></Icon>
          继续添加
        </a-button>
      </template>
    </BasicForm>
  </BasicModal>
</template>
<script lang="ts" name="film-video-scope" setup>
import { ref, toRaw } from "vue";
import { BasicModal, useModalInner } from "/src/components/Modal";
import { BasicForm, useForm } from "/src/components/Form";
import { dramaFormSchema } from "../category.data";
import { saveOrUpdateDrama } from "../category.api";
// import { useMessage } from "/@/hooks/web/useMessage";
import JUpload from "/@/components/Form/src/jeecg/components/JUpload/JUpload.vue";
import { Input } from "ant-design-vue";

const InputTextArea = Input.TextArea;
// 获取emit
const emit = defineEmits(["register", "success"]);
// const { createMessage } = useMessage();

const actorList = ref([
  { actorAvatar: "", actorName: "", actorRole: "", actorIntroduce: "" },
  { actorAvatar: "", actorName: "", actorRole: "", actorIntroduce: "" },
]);

//表单配置
const [registerForm, { resetFields, setFieldsValue, validate }] = useForm({
  schemas: dramaFormSchema,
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
  //update-end---author:wangshuai ---date: 20230829 for：分类字典data.record为空报错------------
  if (data?.record) {
    actorList.value = data.record.actorInfo;
    //表单赋值
    await setFieldsValue({
      ...data.record,
    });
  }
});

async function removeItem(k) {
  if (actorList.value.length < 2) {
    return;
  }
  actorList.value.splice(k, 1);
}

async function appendFormItem() {
  actorList.value.push({
    actorAvatar: "",
    actorName: "",
    actorRole: "",
    actorIntroduce: "",
  });
}

//表单提交事件
async function handleSubmit() {
  try {
    setFieldsValue({ actorInfo: actorList.value });
    let values = await validate();
    values["actorInfo"] = toRaw(actorList.value);
    setModalProps({ confirmLoading: true });
    //提交表单
    await saveOrUpdateDrama(values, values.id != undefined);
    //关闭弹窗
    closeModal();
    //刷新列表(isUpdate:是否编辑;values:表单信息;expandedArr:展开的节点信息)
    emit("success");
  } finally {
    setModalProps({ confirmLoading: false });
  }
}
</script>
