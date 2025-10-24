<template>
  <PageWrapper class="high-form">
    <CollapseContainer title="微信小程序（配置小程序基本配置信息等）">
      <a-spin :spinning="loading1">
        <BasicForm @register="registerFormWx">
          <template #departId="{ model, field }">
            <JSelectDept v-model:value="model[field]" @select="onSelectOk1" :multiple="false" />
          </template>
        </BasicForm>
      </a-spin>
    </CollapseContainer>
    <CollapseContainer title="公众号配置（配置公众号基本配置信息）">
      <a-spin :spinning="loading2">
        <BasicForm @register="registerFormGzh">
          <template #departId="{ model, field }">
            <JSelectDept v-model:value="model[field]" @select="onSelectOk2" :multiple="false" />
          </template>
        </BasicForm>
      </a-spin>
    </CollapseContainer>
    <CollapseContainer title="抖音小程序（配置小程序基本配置信息等）">
      <a-spin :spinning="loading3">
        <BasicForm @register="registerFormDy">
          <template #departId="{ model, field }">
            <JSelectDept v-model:value="model[field]" @select="onSelectOk3" :multiple="false" />
          </template>
        </BasicForm>
      </a-spin>
    </CollapseContainer>
    <CollapseContainer title="快手小程序（配置小程序基本配置信息等)">
      <a-spin :spinning="loading4">
        <BasicForm @register="registerFormKs">
          <template #departId="{ model, field }">
            <JSelectDept v-model:value="model[field]" @select="onSelectOk4" :multiple="false" />
          </template>
        </BasicForm>
      </a-spin>
    </CollapseContainer>
    <!-- <a-card title="仓库管理" :bordered="false"></a-card> -->
  </PageWrapper>
</template>

<script lang="ts" setup>
  import { ref } from 'vue';
  import { BasicForm, useForm } from '@/components/Form';
  import { formSchemaDy, formSchemaGzh, formSchemaKs, formSchemaWechat } from '../category.data';
  import {
    dyInfoByDepartId,
    gzhInfoByDepartId,
    ksInfoByDepartId,
    saveOrUpdateDyConfig,
    saveOrUpdateGzhConfig,
    saveOrUpdateKsConfig,
    saveOrUpdateWxConfig,
    wxInfoByDepartId,
  } from '../category.api';
  import { CollapseContainer } from '@/components/Container';
  import JSelectDept from '@/components/Form/src/jeecg/components/JSelectDept.vue';

  // 获取emit
  // const emit = defineEmits(['register', 'success']);
  // const isUpdate = ref(false);
  // const expandedRowKeys = ref([]);
  // const isSubAdd = ref(false);
  const loading1 = ref(false);
  const loading2 = ref(false);
  const loading3 = ref(false);
  const loading4 = ref(false);

  const [registerFormWx, { setFieldsValue: setFieldsWx, validate: validateWx }] = useForm({
    schemas: formSchemaWechat,
    showActionButtonGroup: true,
    submitButtonOptions: { text: '保存修改', preIcon: '' },
    submitFunc: handleSubmit1,
    actionColOptions: { span: 8 },
    labelCol: {
      xs: { span: 24 },
      sm: { span: 4 },
    },
    wrapperCol: {
      xs: { span: 24 },
      sm: { span: 18 },
    },
  });

  const [registerFormGzh, { setFieldsValue: setFieldsGzh, validate: validateGzh }] = useForm({
    schemas: formSchemaGzh,
    showActionButtonGroup: true,
    submitButtonOptions: { text: '保存修改', preIcon: '' },
    submitFunc: handleSubmit2,
    actionColOptions: { span: 8 },
    labelCol: {
      xs: { span: 24 },
      sm: { span: 4 },
    },
    wrapperCol: {
      xs: { span: 24 },
      sm: { span: 18 },
    },
  });

  const [registerFormDy, { setFieldsValue: setFieldsDy, validate: validateDy }] = useForm({
    schemas: formSchemaDy,
    showActionButtonGroup: true,
    submitButtonOptions: { text: '保存修改', preIcon: '' },
    submitFunc: handleSubmit3,
    actionColOptions: { span: 8 },
    labelCol: {
      xs: { span: 24 },
      sm: { span: 4 },
    },
    wrapperCol: {
      xs: { span: 24 },
      sm: { span: 18 },
    },
  });

  const [registerFormKs, { setFieldsValue: setFieldsKs, validate: validateKs }] = useForm({
    schemas: formSchemaKs,
    showActionButtonGroup: true,
    submitButtonOptions: { text: '保存修改', preIcon: '' },
    submitFunc: handleSubmit4,
    actionColOptions: { span: 8 },
    labelCol: {
      xs: { span: 24 },
      sm: { span: 4 },
    },
    wrapperCol: {
      xs: { span: 24 },
      sm: { span: 18 },
    },
  });

  async function onSelectOk1(_, selectKeys) {
    //处理业务逻辑
    loading1.value = true;
    const departId = selectKeys.value && selectKeys.value.length > 0 ? selectKeys.value[0] : null;
    const res = await wxInfoByDepartId(departId);
    await setFieldsWx(res);
    loading1.value = false;
  }

  async function onSelectOk2(_, selectKeys) {
    //处理业务逻辑
    loading2.value = true;
    const departId = selectKeys.value && selectKeys.value.length > 0 ? selectKeys.value[0] : null;
    const res = await gzhInfoByDepartId(departId);
    await setFieldsGzh(res);
    loading2.value = false;
  }

  async function onSelectOk3(_, selectKeys) {
    //处理业务逻辑
    loading3.value = true;
    const departId = selectKeys.value && selectKeys.value.length > 0 ? selectKeys.value[0] : null;
    const res = await dyInfoByDepartId(departId);
    await setFieldsDy(res);
    loading3.value = false;
  }

  async function onSelectOk4(_, selectKeys) {
    //处理业务逻辑
    loading4.value = true;
    const departId = selectKeys.value && selectKeys.value.length > 0 ? selectKeys.value[0] : null;
    const res = await ksInfoByDepartId(departId);
    await setFieldsKs(res);
    loading4.value = false;
  }

  //表单提交事件
  async function handleSubmit1() {
    try {
      let values = await validateWx();
      //提交表单
      await saveOrUpdateWxConfig(values, values.id != null);
      //展开的节点信息
      // await getExpandKeysByPid(values['pid'], unref(treeData));
      //刷新列表(isUpdate:是否编辑;values:表单信息;expandedArr:展开的节点信息)
      // emit('success', { isUpdate: unref(isUpdate), isSubAdd: unref(isSubAdd), values: { ...values }, expandedArr: unref(expandedRowKeys).reverse() });
    } finally {
    }
  }

  async function handleSubmit2() {
    try {
      let values = await validateGzh();
      //提交表单
      await saveOrUpdateGzhConfig(values, values.id != null);
      //展开的节点信息
      // await getExpandKeysByPid(values['pid'], unref(treeData));
      //刷新列表(isUpdate:是否编辑;values:表单信息;expandedArr:展开的节点信息)
      // emit('success', { isUpdate: unref(isUpdate), isSubAdd: unref(isSubAdd), values: { ...values }, expandedArr: unref(expandedRowKeys).reverse() });
    } finally {
    }
  }

  async function handleSubmit3() {
    try {
      let values = await validateDy();
      //提交表单
      await saveOrUpdateDyConfig(values, values.id != null);
      //展开的节点信息
      // await getExpandKeysByPid(values['pid'], unref(treeData));
      //刷新列表(isUpdate:是否编辑;values:表单信息;expandedArr:展开的节点信息)
      // emit('success', { isUpdate: unref(isUpdate), isSubAdd: unref(isSubAdd), values: { ...values }, expandedArr: unref(expandedRowKeys).reverse() });
    } finally {
    }
  }

  async function handleSubmit4() {
    try {
      let values = await validateKs();
      //提交表单
      await saveOrUpdateKsConfig(values, values.id != null);
      //展开的节点信息
      // await getExpandKeysByPid(values['pid'], unref(treeData));
      //刷新列表(isUpdate:是否编辑;values:表单信息;expandedArr:展开的节点信息)
      // emit('success', { isUpdate: unref(isUpdate), isSubAdd: unref(isSubAdd), values: { ...values }, expandedArr: unref(expandedRowKeys).reverse() });
    } finally {
    }
  }
</script>
