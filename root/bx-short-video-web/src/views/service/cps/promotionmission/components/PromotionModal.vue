<template>
  <BasicModal
    v-bind="$attrs"
    width="40%"
    @register="registerModal"
    destroyOnClose
    :title="getTitle"
    @ok="handleSubmit"
  >
    <BasicForm @register="registerForm" height="600" />
  </BasicModal>
</template>
<script lang="ts" setup>
import { ref } from "vue";
import { BasicModal, useModalInner } from "/src/components/Modal";
import { BasicForm, useForm } from "/src/components/Form";
import { promotionFormSchema } from "../category.data";
import { saveOrUpdatePromotionIntroduce } from "../category.api";

// 获取emit
const emit = defineEmits(["register", "success"]);
const isUpdate = ref(false);

//表单配置
const [registerForm, { resetFields, setFieldsValue, validate }] = useForm({
  schemas: promotionFormSchema,
  showActionButtonGroup: false,
  labelCol: {
    xs: { span: 24 },
    sm: { span: 4 },
  },
  wrapperCol: {
    xs: { span: 24 },
    sm: { span: 18 },
  },
});
//表单赋值
const [registerModal, { setModalProps, closeModal }] = useModalInner(async (data) => {
  //重置表单
  await resetFields();
  setModalProps({ confirmLoading: false, minHeight: 80 });
  isUpdate.value = !!data?.record.id;
  if (data?.record) {
    //表单赋值
    await setFieldsValue({
      ...data.record,
    });
  }
});
//设置标题
const getTitle = "推广说明编辑";

//表单提交事件
async function handleSubmit() {
  try {
    let values = await validate();
    setModalProps({ confirmLoading: true });
    //提交表单
    await saveOrUpdatePromotionIntroduce(values, values.id != null);
    //关闭弹窗
    closeModal();
    //刷新列表(isUpdate:是否编辑;values:表单信息;expandedArr:展开的节点信息)
    emit("success");
  } finally {
    setModalProps({ confirmLoading: false });
  }
}
</script>
