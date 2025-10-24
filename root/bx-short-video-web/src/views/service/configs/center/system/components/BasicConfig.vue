<template>
  <PageWrapper class="high-form">
    <CollapseContainer title="1、云存储配置（图片、视频等静态资源存储）">
      <a-spin :spinning="loading1">
        <BasicForm @register="registerFormStatic">
          <template #departId="{ model, field }">
            <JSelectDept v-model:value="model[field]" @select="onSelectOk" :multiple="false" />
          </template>
        </BasicForm>
      </a-spin>
    </CollapseContainer>
    <!--<CollapseContainer title="2、推广配置（配置推广是否开启、推广比例设置）">
      <a-spin :spinning="loading2">
        <BasicForm @register="registerFormPromotion">
          <template #departId="{ model, field }">
            <JSelectDept
              v-model:value="model[field]"
              @select="onSelectOk1"
              :multiple="false"
            />
          </template>
        </BasicForm>
      </a-spin>
    </CollapseContainer>
     <CollapseContainer title="3、广告解锁剧集">
      <BasicForm @register="registerFormStatic">
        <template #departId="{ model, field }">
          <JSelectDept
            v-model:value="model[field]"
            @select="onSelectOk2"
            :multiple="false"
          />
        </template>
      </BasicForm>
    </CollapseContainer> -->
  </PageWrapper>
</template>

<script lang="ts" setup>
  import { ref, unref } from 'vue';
  import { BasicForm, useForm } from '@/components/Form';
  import { formSchemaStatic, formSchemaPromotion } from '../category.data';
  import { saveOrUpdateStorage, storageInfoByDepartId, promotionSaveOrUpdateStorage, promotionDetail } from '../category.api';
  import { CollapseContainer } from '@/components/Container';
  import { JSelectDept } from '/@/components/Form';

  // 获取emit
  const emit = defineEmits(['register', 'success']);
  const isUpdate = ref(false);
  const expandedRowKeys = ref([]);
  const isSubAdd = ref(false);
  const loading1 = ref(false);
  const loading2 = ref(false);

  // 云存储配置
  const [registerFormStatic, { setFieldsValue, validate }] = useForm({
    schemas: formSchemaStatic,
    showActionButtonGroup: true,
    submitButtonOptions: { text: '保存修改', preIcon: '' },
    submitFunc: handleSubmit,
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
  // 推广配置
  const [registerFormPromotion, { setFieldsValue: setFieldsValuePromotion, validate: validatePromotion }] = useForm({
    schemas: formSchemaPromotion,
    showActionButtonGroup: true,
    submitButtonOptions: { text: '保存修改', preIcon: '' },
    submitFunc: handleSubmitPromotion,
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

  async function onSelectOk(_, selectKeys) {
    //处理业务逻辑
    const departId = selectKeys.value && selectKeys.value.length > 0 ? selectKeys.value[0] : null;
    const res = await storageInfoByDepartId(departId);
    await setFieldsValue(res);
  }
  async function onSelectOk1(_, selectKeys) {
    //处理业务逻辑
    const departId = selectKeys.value && selectKeys.value.length > 0 ? selectKeys.value[0] : null;
    const res = await promotionDetail(departId);
    await setFieldsValuePromotion(res);
  }
  // async function onSelectOk2(_, selectKeys) {
  //处理业务逻辑
  // const departId =
  //     selectKeys.value && selectKeys.value.length > 0 ? selectKeys.value[0] : null;
  // const res = await storageInfoByDepartId(departId);
  // await setFieldsValue(res);
  // }

  //表单提交事件
  async function handleSubmit() {
    try {
      let values = await validate();
      loading1.value = true;
      //提交表单
      await saveOrUpdateStorage(values, values.id != null);
      //展开的节点信息
      // await getExpandKeysByPid(values['pid'], unref(treeData));
      //刷新列表(isUpdate:是否编辑;values:表单信息;expandedArr:展开的节点信息)
      emit('success', {
        isUpdate: unref(isUpdate),
        isSubAdd: unref(isSubAdd),
        values: { ...values },
        expandedArr: unref(expandedRowKeys).reverse(),
      });
    } finally {
      loading1.value = false;
    }
  }
  //表单提交事件
  async function handleSubmitPromotion() {
    try {
      let values = await validatePromotion();
      loading2.value = true;
      console.log('values=', values);
      //提交表单
      await promotionSaveOrUpdateStorage(values, values.id != undefined);
      const res = await promotionDetail(values.departId);
      await setFieldsValuePromotion(res);
      //展开的节点信息
      // await getExpandKeysByPid(values['pid'], unref(treeData));
      //刷新列表(isUpdate:是否编辑;values:表单信息;expandedArr:展开的节点信息)
      emit('success', {
        isUpdate: unref(isUpdate),
        isSubAdd: unref(isSubAdd),
        values: { ...values },
        expandedArr: unref(expandedRowKeys).reverse(),
      });
    } finally {
      loading2.value = false;
    }
  }
</script>
