<template>
  <PageWrapper class="high-form">
    <CollapseContainer title="1、系统配置（配置系统基本信息如LOGO、图标、站点名称等）">
      <a-spin :spinning="loading1">
        <BasicForm @register="registerFormSys">
          <template #departId="{ model, field }">
            <JSelectDept :disabled="!izAdmin" v-model:value="model[field]" @select="onSelectOk1" :multiple="false" />
          </template>
          <template #brandLogo="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传企业品牌标志（LOGO）</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高为800*800,比例为1:1的图片最佳 </div>
          </template>
        </BasicForm>
      </a-spin>
    </CollapseContainer>
    <CollapseContainer title="2、会员配置（配置会员默认信息、图标、描述等）">
      <a-spin :spinning="loading2">
        <BasicForm @register="registerFormMember">
          <template #departId="{ model, field }">
            <JSelectDept :disabled="!izAdmin" v-model:value="model[field]" @select="onSelectOk2" :multiple="false" />
          </template>
          <template #backgRound="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传会员背景图片）</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高为800*800,比例为1:1的图片最佳 </div>
          </template>
          <template #backgLogo="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传会员图标）</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高为800*800,比例为1:1的图片最佳 </div>
          </template>
        </BasicForm>
      </a-spin>
    </CollapseContainer>
    <CollapseContainer title="3、充值设置">
      <a-spin :spinning="loading3">
        <BasicForm @register="registerFormRecharge">
          <template #departId="{ model, field }">
            <JSelectDept v-model:value="model[field]" :disabled="!izAdmin" @select="onSelectOk3" :multiple="false" />
          </template>
        </BasicForm>
      </a-spin>
    </CollapseContainer>
    <CollapseContainer title="4、签到福利配置（配置签到基本信息、图标等）">
      <a-spin :spinning="loading4">
        <BasicForm @register="registerFormSign">
          <template #departId="{ model, field }">
            <JSelectDept v-model:value="model[field]" :disabled="!izAdmin" @select="onSelectOk4" :multiple="false" />
          </template>
          <template #checkInIcon="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传签到图标</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高比例为1:1的图片最佳</div>
          </template>
          <template #checkInBackground="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传签到背景</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高710px*88px的图片最佳 </div>
          </template>
          <template #missionIcon="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传任务图标</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高比例为1:1的图片最佳 </div>
          </template>
          <template #currencyValueIcon="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传币值图标</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高比例为1:1的图片最佳 </div>
          </template>
          <template #unclaimedIcon="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传未领图标</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高比例为1:1的图片最佳</div>
          </template>
          <template #receivedIcon="{ model, field }">
            <JUpload :max-count="1" v-model:value="model[field]" file-type="image" :data="{ custom: '1' }" />
            <div style="color: #999; font-size: 12px">1、请上传已领图标</div>
            <div style="color: #999; font-size: 12px"> 2、点击上传图片，支持JPG、PNG、JPEG最多可支持1张，单个文件大小不超过10MB </div>
            <div style="color: #999; font-size: 12px"> 3、建议上传宽高比例为1:1的图片最佳 </div>
          </template>
        </BasicForm>
      </a-spin>
    </CollapseContainer>
    <!-- <a-card title="仓库管理" :bordered="false"></a-card> -->
  </PageWrapper>
</template>

<script lang="ts" setup>
  import JUpload from '/@/components/Form/src/jeecg/components/JUpload/JUpload.vue';
  import { ref, onMounted } from 'vue';
  import { JSelectDept } from '/@/components/Form';
  import { BasicForm, useForm } from '/src/components/Form';
  import { formSchemaSys, formSchemaMember, formSchemaRecharge, formSchemaSign } from '../category.data';
  import {
    saveOrUpdateSystem,
    saveOrUpdateMember,
    saveOrUpdateRecharge,
    systemInfoByDepartId,
    memberInfoByDepartId,
    rechargeInfoByDepartId,
    currentDepartId,
    siginInfoByDepartId,
    updateSiginConfig,
  } from '../category.api';
  import { CollapseContainer } from '/@/components/Container/index';
  import { useUserStore } from '/@/store/modules/user';

  // 获取emit
  const emit = defineEmits(['register', 'success']);
  // const isUpdate = ref(false);
  const izAdmin = ref(false);
  const loading1 = ref(false);
  const loading2 = ref(false);
  const loading3 = ref(false);
  const loading4 = ref(false);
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
  const [registerFormSys, { setFieldsValue: setFieldsValueSys, validate: validateSys }] = useForm({
    schemas: formSchemaSys,
    showActionButtonGroup: true,
    submitButtonOptions: { text: '保存修改', preIcon: '' },
    submitFunc: handleSubmit1,
    actionColOptions: { span: 7 },
    labelCol: {
      xs: { span: 24 },
      sm: { span: 2 },
    },
    wrapperCol: {
      xs: { span: 24 },
      sm: { span: 16 },
    },
  });

  const [registerFormMember, { setFieldsValue: setFieldsValueMember, validate: validateMember }] = useForm({
    schemas: formSchemaMember,
    showActionButtonGroup: true,
    submitButtonOptions: { text: '保存修改', preIcon: '' },
    submitFunc: handleSubmit2,
    actionColOptions: { span: 7 },
    labelCol: {
      xs: { span: 24 },
      sm: { span: 2 },
    },
    wrapperCol: {
      xs: { span: 24 },
      sm: { span: 16 },
    },
  });

  const [registerFormRecharge, { setFieldsValue: setFieldsValueRecharge, validate: validateRecharge }] = useForm({
    schemas: formSchemaRecharge,
    showActionButtonGroup: true,
    submitButtonOptions: { text: '保存修改', preIcon: '' },
    submitFunc: handleSubmit3,
    actionColOptions: { span: 7 },
    labelCol: {
      xs: { span: 24 },
      sm: { span: 2 },
    },
    wrapperCol: {
      xs: { span: 24 },
      sm: { span: 16 },
    },
  });

  const [registerFormSign, { setFieldsValue: setFieldsValueSign, validate: validateSign }] = useForm({
    schemas: formSchemaSign,
    showActionButtonGroup: true,
    submitButtonOptions: { text: '保存修改', preIcon: '' },
    submitFunc: handleSubmit4,
    actionColOptions: { span: 7 },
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
      setFieldsValueSys({ departId: departId.value });
      setFieldsValueMember({ departId: departId.value });
      setFieldsValueRecharge({ departId: departId.value });
      setFieldsValueSign({ departId: departId.value });
    });
  }

  async function onSelectOk1(_, selectKeys) {
    //处理业务逻辑
    departId.value = selectKeys.value && selectKeys.value.length > 0 ? selectKeys.value[0] : null;
    const res = await systemInfoByDepartId(departId.value);
    await setFieldsValueSys(res);
    await setFieldsValueMember({ departId: departId.value });
    await setFieldsValueRecharge({ departId: departId.value });
    await setFieldsValueSign({ departId: departId.value });
  }
  async function onSelectOk2(_, selectKeys) {
    //处理业务逻辑
    departId.value = selectKeys.value && selectKeys.value.length > 0 ? selectKeys.value[0] : null;
    const res = await memberInfoByDepartId(departId.value);
    await setFieldsValueMember(res);
    await setFieldsValueSys({ departId: departId.value });
    await setFieldsValueRecharge({ departId: departId.value });
    await setFieldsValueSign({ departId: departId.value });
  }
  async function onSelectOk3(_, selectKeys) {
    //处理业务逻辑
    departId.value = selectKeys.value && selectKeys.value.length > 0 ? selectKeys.value[0] : null;
    const res = await rechargeInfoByDepartId(departId.value);
    await setFieldsValueRecharge(res);
    await setFieldsValueMember({ departId: departId.value });
    await setFieldsValueSys({ departId: departId.value });
    await setFieldsValueSign({ departId: departId.value });
  }

  async function onSelectOk4(_, selectKeys) {
    //处理业务逻辑
    departId.value = selectKeys.value && selectKeys.value.length > 0 ? selectKeys.value[0] : null;
    const res = await siginInfoByDepartId(departId.value);
    res.exchangeMall = res.exchangeMall.toString();
    res.signInSwitch = res.signInSwitch.toString();
    await setFieldsValueSign(res);
    await setFieldsValueMember({ departId: departId.value });
    await setFieldsValueSign({ departId: departId.value });
    await setFieldsValueSys({ departId: departId.value });
  }

  //表单提交事件
  async function handleSubmit1() {
    try {
      loading1.value = true;
      let values = await validateSys();
      //提交表单
      await saveOrUpdateSystem(values, values.id);
    } finally {
      loading1.value = false;
    }
  }
  async function handleSubmit2() {
    try {
      loading2.value = true;
      let values = await validateMember();
      //提交表单
      await saveOrUpdateMember(values, values.id);
    } finally {
      loading2.value = false;
    }
  }
  async function handleSubmit3() {
    try {
      loading3.value = true;
      let values = await validateRecharge();
      //提交表单
      await saveOrUpdateRecharge(values, values.id);
    } finally {
      loading3.value = false;
    }
  }

  async function handleSubmit4() {
    try {
      loading4.value = true;
      let values = await validateSign();
      //提交表单
      await updateSiginConfig(values, values.id);
    } finally {
      loading4.value = false;
    }
  }

  onMounted(() => {
    currentUserDepartId();
  });
</script>
