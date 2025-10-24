<template>
  <PageWrapper class="high-form">
    <CollapseContainer title="1、微信小程序（配置小程序基本信息如LOGO、图标、名称等）">
      <a-spin :spinning="loading">
        <BasicForm @register="registerFormWechat">
          <template #departId="{ model, field }">
            <JSelectDept :disabled="!izAdmin" v-model:value="model[field]" @select="onSelectOk1" :multiple="false" />
          </template>
          <template #brandLogo="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传企业品牌标志（LOGO）</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高为800*800,比例为1:1的图片最佳 </div>
          </template>
          <template #themeLogo="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传小程序默认头像</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高为800*800,比例为1:1的图片最佳 </div>
          </template>
          <template #avatarLogo="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传小程序默认头像背景</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高为800*800,比例为1:1的图片最佳 </div>
          </template>
          <template #operationLogo="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传小程序默认运营图标</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高为800*800,比例为1:1的图片最佳 </div>
          </template>
        </BasicForm>
      </a-spin>
    </CollapseContainer>
    <CollapseContainer title="2、快手小程序（配置小程序基本信息如LOGO、图标、名称等）">
      <a-spin :spinning="loading">
        <BasicForm @register="registerFormKs">
          <template #departId="{ model, field }">
            <JSelectDept :disabled="!izAdmin" v-model:value="model[field]" @select="onSelectOk2" :multiple="false" />
          </template>
          <template #brandLogo="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传企业品牌标志（LOGO）</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高为800*800,比例为1:1的图片最佳 </div>
          </template>
          <template #themeLogo="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传小程序默认头像</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高为800*800,比例为1:1的图片最佳 </div>
          </template>
          <template #avatarLogo="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传小程序默认头像背景</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高为800*800,比例为1:1的图片最佳 </div>
          </template>
          <template #operationLogo="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传小程序默认运营图标</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高为800*800,比例为1:1的图片最佳 </div>
          </template>
        </BasicForm>
      </a-spin>
    </CollapseContainer>
    <CollapseContainer title="3、抖音小程序（配置小程序基本信息如LOGO、图标、名称等）">
      <a-spin :spinning="loading">
        <BasicForm @register="registerFormDy">
          <template #departId="{ model, field }">
            <JSelectDept :disabled="!izAdmin" v-model:value="model[field]" @select="onSelectOk3" :multiple="false" />
          </template>
          <template #brandLogo="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传企业品牌标志（LOGO）</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高为800*800,比例为1:1的图片最佳 </div>
          </template>
          <template #themeLogo="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传小程序默认头像</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高为800*800,比例为1:1的图片最佳 </div>
          </template>
          <template #avatarLogo="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传小程序默认头像背景</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高为800*800,比例为1:1的图片最佳 </div>
          </template>
          <template #operationLogo="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传小程序默认运营图标</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高为800*800,比例为1:1的图片最佳 </div>
          </template>
        </BasicForm>
      </a-spin>
    </CollapseContainer>
    <!-- <a-card title="仓库管理" :bordered="false"></a-card> -->
  </PageWrapper>
</template>

<script lang="ts" setup>
  import { ref, onMounted } from 'vue';
  import { BasicForm, useForm } from '@/components/Form';
  import { formSchemaDy, formSchemaWechat, formSchemaKs } from '../category.data';
  import {
    updateWxConfig,
    wxInfoByDepartId,
    currentDepartId,
    dyInfoByDepartId,
    ksInfoByDepartId,
    updateDyConfig,
    updateKsConfig,
  } from '../category.api';
  import { CollapseContainer } from '/@/components/Container/index';
  import { JSelectDept } from '/@/components/Form';
  import JUpload from '/@/components/Form/src/jeecg/components/JUpload/JUpload.vue';
  import { useUserStore } from '/@/store/modules/user';

  const izAdmin = ref(false);
  const loading = ref(false);
  const departId = ref('');

  onMounted(() => {
    const userStore = useUserStore();

    izAdmin.value = userStore.getUserInfo['orgType'] === '1';
    if (!izAdmin.value) {
      // departId.value = userStore.getUserInfo["departIds"].split(",")[0];
      currentUserDepartId();
    }
  });

  //表单配置
  const [registerFormWechat, { setFieldsValue: setFieldsWx, validate: validateWx }] = useForm({
    schemas: formSchemaWechat,
    showActionButtonGroup: true,
    submitButtonOptions: { text: '保存修改', preIcon: '' },
    submitFunc: handleSubmit1,
    actionColOptions: { span: 8 },
    labelCol: {
      xs: { span: 24 },
      sm: { span: 2 },
    },
    wrapperCol: {
      xs: { span: 24 },
      sm: { span: 16 },
    },
  });

  const [registerFormKs, { setFieldsValue: setFieldsKS, validate: validateKs }] = useForm({
    schemas: formSchemaKs,
    showActionButtonGroup: true,
    submitButtonOptions: { text: '保存修改', preIcon: '' },
    submitFunc: handleSubmit2,
    actionColOptions: { span: 8 },
    labelCol: {
      xs: { span: 24 },
      sm: { span: 2 },
    },
    wrapperCol: {
      xs: { span: 24 },
      sm: { span: 16 },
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
      sm: { span: 2 },
    },
    wrapperCol: {
      xs: { span: 24 },
      sm: { span: 16 },
    },
  });

  function currentUserDepartId() {
    currentDepartId().then((res) => {
      departId.value = res;
      setFieldsWx({ departId: departId.value });
      setFieldsKS({ departId: departId.value });
      setFieldsDy({ departId: departId.value });
      // setFieldsValueMember({ departId: departId.value });
      // setFieldsValueRecharge({ departId: departId.value });
    });
  }

  async function onSelectOk1(_, selectKeys) {
    //处理业务逻辑
    departId.value = selectKeys.value && selectKeys.value.length > 0 ? selectKeys.value[0] : null;
    const res = await wxInfoByDepartId(departId.value);
    await setFieldsWx(res);
  }

  async function onSelectOk2(_, selectKeys) {
    //处理业务逻辑
    departId.value = selectKeys.value && selectKeys.value.length > 0 ? selectKeys.value[0] : null;
    const res = await ksInfoByDepartId(departId.value);
    await setFieldsKS(res);
  }
  async function onSelectOk3(_, selectKeys) {
    //处理业务逻辑
    departId.value = selectKeys.value && selectKeys.value.length > 0 ? selectKeys.value[0] : null;
    const res = await dyInfoByDepartId(departId.value);
    await setFieldsDy(res);
  }

  //表单提交事件
  async function handleSubmit1() {
    try {
      loading.value = true;
      let values = await validateWx();
      //提交表单
      await updateWxConfig(values);
    } finally {
      loading.value = false;
    }
  }
  async function handleSubmit2() {
    try {
      loading.value = true;
      let values = await validateKs();
      //提交表单
      await updateKsConfig(values, values.id != null);
    } finally {
      loading.value = false;
    }
  }

  async function handleSubmit3() {
    try {
      loading.value = true;
      let values = await validateDy();
      //提交表单
      await updateDyConfig(values, values.id != null);
    } finally {
      loading.value = false;
    }
  }
</script>
