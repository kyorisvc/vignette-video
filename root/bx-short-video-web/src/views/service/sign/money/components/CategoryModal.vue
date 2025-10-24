<template>
  <BasicModal v-bind="$attrs" @register="registerModal" destroyOnClose title="任务编辑" @ok="handleSubmit">
    <BasicForm @register="registerForm" @submit="handleSubmit" style="margin-top: 50px; margin-left: 50px" />
  </BasicModal>
</template>
<script lang="ts" setup>
  import { ref, computed, unref } from 'vue';
  import { BasicModal, useModalInner } from '/src/components/Modal';
  import { BasicForm, useForm } from '/src/components/Form';
  import { editFormSchemas } from '../category.data';
  import { orderPayRechargeList } from '../category.api';
  // import { BasicTable, useTable } from "/@/components/Table";

  const memberName = ref('');

  //表单配置
  const [registerForm] = useForm({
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
  });

  //表单赋值
  const [registerModal, { setModalProps, closeModal }] = useModalInner(async (data) => {
    memberName.value = data.memberName;
    await reload();
  });

  //表单提交事件
  async function handleSubmit() {
    closeModal();
  }
</script>
