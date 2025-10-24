<template>
  <BasicModal
    v-bind="$attrs"
    width="40%"
    @register="registerModal"
    destroyOnClose
    :title="getTitle"
    @ok="handleSubmit"
  >
    <BasicForm @register="registerForm">
      <template #paymentCode="{ model, field }">
        <JUpload
          :max-count="1"
          :disabled="true"
          v-model:value="model[field]"
          file-type="image"
          :data="{ custom: '1' }"
        >
        </JUpload>
        <!-- <span style="color: #999; font-size: 12px">点击上传图片，支持JPG、PNG、JPEG，bmp，gif最多可支持1张，单个文件大小不超过10MB</span> -->
      </template>
      <template #withdrawAnnex="{ model, field }">
        <JUpload
          :max-count="1"
          v-model:value="model[field]"
          file-type="image"
          :data="{ custom: '1' }"
        >
        </JUpload>
      </template>
    </BasicForm>
  </BasicModal>
</template>
<script lang="ts" setup>
import { ref, computed, unref } from "vue";
import { BasicModal, useModalInner } from "/src/components/Modal";
import { BasicForm, useForm } from "/src/components/Form";
import { formSchema } from "../category.data";
import { saveOrUpdateDict } from "../category.api";
import JUpload from "/@/components/Form/src/jeecg/components/JUpload/JUpload.vue";

// 获取emit
const emit = defineEmits(["register", "success"]);
const isUpdate = ref(false);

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
const getTitle = computed(() => (!unref(isUpdate) ? "新增道具" : "编辑道具"));

//表单提交事件
async function handleSubmit() {
  try {
    let values = await validate();
    setModalProps({ confirmLoading: true });
    values["withdrawState"] = 2;
    //提交表单
    await saveOrUpdateDict(values, isUpdate.value);
    //关闭弹窗
    closeModal();
    //刷新列表(isUpdate:是否编辑;values:表单信息;expandedArr:展开的节点信息)
    emit("success");
  } finally {
    setModalProps({ confirmLoading: false });
  }
}
</script>
