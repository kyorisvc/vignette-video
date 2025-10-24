<template>
  <BasicModal v-bind="$attrs" @register="registerModal" destroyOnClose title="商品编辑" @ok="handleSubmit">
    <BasicForm @register="registerForm" @submit="handleSubmit" style="margin-top: 50px; margin-left: 50px">
      <template #goodsImg="{ model, field }">
        <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
        <div style="color: #999; font-size: 12px">1、请上传小程序默认头像背景</div>
        <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
        <div style="color: #999; font-size: 12px"> 3、建议上传宽高为800*800,比例为1:1的图片最佳 </div>
      </template>
    </BasicForm>
  </BasicModal>
</template>
<script lang="ts" setup>
  import { ref } from 'vue';
  import { BasicModal, useModalInner } from '/src/components/Modal';
  import { BasicForm, useForm } from '/src/components/Form';
  import { editFormSchemas } from '../category.data';
  import { saveOrUpdateGoods } from '../category.api';
  import JUpload from '../../../../../components/Form/src/jeecg/components/JUpload/JUpload.vue';
  // import { BasicTable, useTable } from "/@/components/Table";

  // const memberName = ref('');
  const emit = defineEmits(['success']);
  const isUpdate = ref(false);
  //表单配置
  const [registerForm, { validate, setFieldsValue }] = useForm({
    //注册表单列
    schemas: editFormSchemas,
    //回车提交
    autoSubmitOnEnter: true,
    //不显示重置按钮
    showResetButton: false,
    //自定义提交按钮文本和图标
    submitButtonOptions: { text: '提交', preIcon: '' },
    //查询列占比 24代表一行 取值范围 0-24
    actionColOptions: { span: 17 },
    showActionButtonGroup: false,
  });

  //表单赋值
  const [registerModal, { closeModal }] = useModalInner(async (data) => {
    isUpdate.value = data.isUpdate;
    if (isUpdate.value) {
      data.record.goodsState = data.record.goodsState + '';
      await setFieldsValue({ ...data.record });
    }
  });

  //表单提交事件
  async function handleSubmit() {
    const values = await validate();
    const res = await saveOrUpdateGoods(values, isUpdate.value);
    if (res == '添加成功！') {
      emit('success', values);
      closeModal();
    }
    if (res == '编辑成功!') {
      emit('success', values);
      closeModal();
    }
  }
</script>
