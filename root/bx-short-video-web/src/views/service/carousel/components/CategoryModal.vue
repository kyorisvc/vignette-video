<template>
  <BasicModal
    v-bind="$attrs"
    @register="registerModal"
    destroyOnClose
    title="新增轮播"
    @ok="handleSubmit"
    :showOkBtn="okBtn"
    :showCancelBtn="cancelBtn"
  >
    <BasicForm @register="registerForm" style="margin-top: 50px; margin-left: 50px">
      <template #carousel="{ model, field }">
        <JUpload :max-count="1" v-model:value="model[field]" :disabled="isdisabled" file-type="image" :data="{ custom: '1' }" />
        <div style="color: #999; font-size: 12px">点击上传图片，支持JPG、PNG、JPEG，bmp，gif最多可支持1张，单个文件大小不超过10MB</div>
      </template>
    </BasicForm>
  </BasicModal>
</template>
<script lang="ts" setup>
  import { ref } from 'vue';
  import { BasicModal, useModalInner } from '@/components/Modal';
  import { BasicForm, useForm } from '@/components/Form';
  import { formSchema, detailSchema } from '../category.data';
  import JUpload from '../../../../components/Form/src/jeecg/components/JUpload/JUpload.vue';
  import { saveOrUpdateCarousel } from '../category.api';
  const emit = defineEmits(['success']);
  const isUpdate = ref(false);
  const okBtn = ref(true);
  const cancelBtn = ref(true);
  const isdisabled = ref(false);
  //表单配置
  const [registerForm, { getFieldsValue, setFieldsValue, updateSchema }] = useForm({
    //注册表单列
    schemas: formSchema,
    //回车提交
    autoSubmitOnEnter: false,
    //不显示重置按钮
    showResetButton: false,
    showActionButtonGroup: false,
    //自定义提交按钮文本和图标
    submitButtonOptions: { text: '提交', preIcon: '' },
    //查询列占比 24代表一行 取值范围 0-24
    actionColOptions: { span: 17 },
  });
  //表单赋值
  const [registerModal, { closeModal }] = useModalInner(async (data) => {
    isUpdate.value = data.isUpdate;
    if (data.isUpdate) {
      data.record.status = data.record.status + '';
      data.record.position = data.record.position + '';
      data.record.identifier = data.record.identifier + '';
      await setFieldsValue({ ...data.record });
    }
    if (data.isDetail) {
      data.record.status = data.record.status + '';
      data.record.position = data.record.position + '';
      data.record.identifier = data.record.identifier + '';
      okBtn.value = false;
      cancelBtn.value = false;
      isdisabled.value = true;
      await updateSchema(detailSchema);
      await setFieldsValue({ ...data.record });
    }
  });

  //表单提交事件
  async function handleSubmit() {
    let params = getFieldsValue();
    console.log(params, 'params');
    const res = await saveOrUpdateCarousel(params, isUpdate.value);
    console.log(res, 'res');
    if (res == '添加成功') {
      closeModal();
      emit('success');
    }
    if (res == '修改成功') {
      closeModal();
      emit('success');
    }
  }
</script>
