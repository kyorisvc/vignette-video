<template>
  <BasicModal
    v-bind="$attrs"
    @register="registerModal"
    destroyOnClose
    :title="getTitle"
    @ok="handleSubmit"
  >
    <BasicForm @register="registerForm" />
  </BasicModal>
</template>
<script lang="ts" setup>
import { BasicModal, useModalInner } from "/src/components/Modal";
import { BasicForm, useForm } from "/src/components/Form";
import { formSchema } from "../category.data";
import { dramaBind } from "../category.api";

// 获取emit
const emit = defineEmits(["register", "success"]);

//表单配置
const [registerForm, { resetFields, setFieldsValue, validate }] = useForm({
  schemas: formSchema,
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
    //表单赋值
    await setFieldsValue({
      ...data.record,
    });
  }
});
//设置标题
const getTitle = "关联剧目";

//表单提交事件
async function handleSubmit() {
  try {
    let values = await validate();
    console.log("values=", values);
    setModalProps({ confirmLoading: true });
    //提交表单
    await dramaBind(values);
    //关闭弹窗
    closeModal();
    emit("success");
  } finally {
    setModalProps({ confirmLoading: false });
  }
}
</script>
