<template>
  <BasicModal
    v-bind="$attrs"
    @register="registerModal"
    destroyOnClose
    :title="getTitle"
    @ok="handleSubmit"
  >
    <BasicForm @register="registerForm" :disabled="isDetail">
      <template #itemUrl="{ model, field }">
        <JUpload
          :max-count="1"
          v-model:value="model[field]"
          file-type="image"
          :data="{ custom: '1' }"
        ></JUpload>
        <span style="color: #999; font-size: 12px"
          >点击上传图片，支持JPG、PNG、JPEG，bmp，gif最多可支持1张，文件大小不超过200K;图片必须是200*200像素</span
        >
      </template>
      <template #packageUrl="{ model, field }">
        <JUpload
          :max-count="1"
          v-model:value="model[field]"
          file-type="image"
          :data="{ custom: '1' }"
        ></JUpload>
        <span style="color: #999; font-size: 12px"
          >点击上传图片，支持JPG、PNG、JPEG，bmp，gif最多可支持1张，文件大小不超过200K;图片必须是200*200像素</span
        >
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
const isUpdate = ref(true);
const expandedRowKeys = ref([]);
const treeData = ref([]);
const isSubAdd = ref(false);
const isDetail = ref(false);
//表单配置
const [registerForm, { resetFields, setFieldsValue, validate, updateSchema }] = useForm({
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
  expandedRowKeys.value = [];
  setModalProps({ confirmLoading: false, minHeight: 80 });
  isUpdate.value = !!data?.isUpdate;
  isDetail.value = !!data?.isDetail;
  //update-begin---author:wangshuai ---date: 20230829 for：分类字典data.record为空报错------------
  isSubAdd.value = !data?.isUpdate && data.record && data.record.id;
  //update-end---author:wangshuai ---date: 20230829 for：分类字典data.record为空报错------------
  if (data?.record) {
    //表单赋值
    await setFieldsValue({
      ...data.record,
    });
  }
  updateSchema({
    field: "pid",
    componentProps: { treeData },
  });
});
//设置标题
const getTitle = computed(() => (!unref(isUpdate) ? "新增套餐" : "编辑套餐"));

//表单提交事件
async function handleSubmit() {
  try {
    let values = await validate();
    setModalProps({ confirmLoading: true });
    //提交表单
    await saveOrUpdateDict(values, isUpdate.value);
    //关闭弹窗
    closeModal();
    emit("success");
  } finally {
    setModalProps({ confirmLoading: false });
  }
}
</script>
