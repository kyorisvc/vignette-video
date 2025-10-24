<template>
  <BasicModal
    v-bind="$attrs"
    @register="registerModal"
    destroyOnClose
    :title="getTitle"
    @ok="handleSubmit"
  >
    <BasicForm @register="registerForm" :disabled="isDetail" />
  </BasicModal>
</template>
<script lang="ts" setup>
import { ref } from "vue";
import { BasicModal, useModalInner } from "/src/components/Modal";
import { BasicForm, useForm } from "/src/components/Form";
import { FormSchema } from "/@/components/Table";
import { replaceLocalInfo } from "../category.api";

// 获取emit
const emit = defineEmits(["register", "success"]);
const isDetail = ref(false);
const options = ref([]);
const oldSeriesId = ref("");

const replaceFormSchema: FormSchema[] = [
  {
    label: "",
    field: "id",
    component: "Input",
    show: false,
  },
  {
    label: "可替换剧集",
    field: "newMediaId",
    required: true,
    component: "Select",
    componentProps: {
      options,
    },
  },
];
//表单配置
const [registerForm, { resetFields, setFieldsValue, validate }] = useForm({
  schemas: replaceFormSchema,
  showActionButtonGroup: false,
  labelCol: {
    xs: { span: 24 },
    sm: { span: 6 },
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
    options.value = data.record.newInfo.map((item) => {
      return { value: item.id, label: item.videoName + " " + item.createTime };
    });
    oldSeriesId.value = data.record.oldSeriesId;
  }
});
//设置标题
const getTitle = "选择替换剧集";

//表单提交事件
async function handleSubmit() {
  try {
    let values = await validate();
    values["oldMediaId"] = oldSeriesId.value;
    setModalProps({ confirmLoading: true });
    // 提交表单
    await replaceLocalInfo(values);
    // 关闭弹窗
    closeModal();
    emit("success");
  } finally {
    setModalProps({ confirmLoading: false });
  }
}
</script>
