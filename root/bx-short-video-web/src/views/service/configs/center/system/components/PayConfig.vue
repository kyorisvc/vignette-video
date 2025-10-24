<template>
  <PageWrapper class="high-form">
    <CollapseContainer title="1、微信支付">
      <a-spin :spinning="loading1">
        <BasicForm @register="registerFormPay">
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
    <CollapseContainer title="2、小程序虚拟支付">
      <a-spin :spinning="loading2">
        <BasicForm @register="registerFormFakePay">
          <template #departId="{ model, field }">
            <JSelectDept
              v-model:value="model[field]"
              @select="onSelectOk2"
              :multiple="false"
            />
          </template>
        </BasicForm>
      </a-spin>
    </CollapseContainer>
    <CollapseContainer title="3、抖音支付">
      <a-spin :spinning="loading3">
        <BasicForm @register="registerFormDyPay">
          <template #departId="{ model, field }">
            <JSelectDept
              v-model:value="model[field]"
              @select="onSelectOk3"
              :multiple="false"
            />
          </template>
        </BasicForm>
      </a-spin>
    </CollapseContainer>
    <CollapseContainer title="4、快手支付">
      <a-spin :spinning="loading4">
        <BasicForm @register="registerFormKsPay">
          <template #departId="{ model, field }">
            <JSelectDept
              v-model:value="model[field]"
              @select="onSelectOk4"
              :multiple="false"
            />
          </template>
        </BasicForm>
      </a-spin>
    </CollapseContainer>
    <!-- <a-card title="仓库管理" :bordered="false"></a-card> -->
  </PageWrapper>
</template>

<script lang="ts" setup>
import { ref, computed, unref } from "vue";
import { BasicForm, useForm } from "/src/components/Form";
import {
  formSchemaWechatPay,
  formSchemaFakePay,
  formSchemaDyPay,
  formSchemaKsPay,
} from "../category.data";
import {
  saveOrUpdateWxPayConfig,
  saveOrUpdateWxFakePayConfig,
  saveOrUpdateDyPayConfig,
  wxPayInfoByDepartId,
  wxFakePayInfoByDepartId,
  dyPayInfoByDepartId,
  ksPayInfoByDepartId,
  saveOrUpdateKsPayConfig,
} from "../category.api";
import { CollapseContainer } from "/@/components/Container/index";
import { JSelectDept } from "/@/components/Form";

// 获取emit
const emit = defineEmits(["register", "success"]);
const isUpdate = ref(false);
const loading1 = ref(false);
const loading2 = ref(false);
const loading3 = ref(false);
const loading4 = ref(false);
//表单配置
const [registerFormPay, { setFieldsValue, validate }] = useForm({
  schemas: formSchemaWechatPay,
  showActionButtonGroup: true,
  submitButtonOptions: { text: "保存修改", preIcon: "" },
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
const [
  registerFormFakePay,
  { setFieldsValue: setFieldsValueFp, validate: validateFp },
] = useForm({
  schemas: formSchemaFakePay,
  showActionButtonGroup: true,
  submitButtonOptions: { text: "保存修改", preIcon: "" },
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

const [
  registerFormDyPay,
  { setFieldsValue: setFieldsValueDy, validate: validateDy },
] = useForm({
  schemas: formSchemaDyPay,
  showActionButtonGroup: true,
  submitButtonOptions: { text: "保存修改", preIcon: "" },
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

const [
  registerFormKsPay,
  { setFieldsValue: setFieldsValueKs, validate: validateKs },
] = useForm({
  schemas: formSchemaKsPay,
  showActionButtonGroup: true,
  submitButtonOptions: { text: "保存修改", preIcon: "" },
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
  const departId =
    selectKeys.value && selectKeys.value.length > 0 ? selectKeys.value[0] : null;
  const res = await wxPayInfoByDepartId(departId);
  await setFieldsValue(res);
  if (res) {
    await setFieldsValueFp({ departId: res["departId"] });
  }
  loading1.value = false;
}

async function onSelectOk2(_, selectKeys) {
  //处理业务逻辑
  loading2.value = true;
  const departId =
    selectKeys.value && selectKeys.value.length > 0 ? selectKeys.value[0] : null;
  const res = await wxFakePayInfoByDepartId(departId);
  await setFieldsValueFp(res);
  if (res) {
    await setFieldsValue({ departId: res["departId"] });
  }
  loading2.value = false;
}

async function onSelectOk3(_, selectKeys) {
  //处理业务逻辑
  console.log(1);
  loading3.value = true;
  const departId =
    selectKeys.value && selectKeys.value.length > 0 ? selectKeys.value[0] : null;
  console.log(2);
  const res = await dyPayInfoByDepartId(departId);
  console.log(3);
  await setFieldsValueDy(res);
  console.log(4);
  if (res) {
    await setFieldsValueDy({ departId: res["departId"] });
  }
  console.log(5);
  loading3.value = false;
}

async function onSelectOk4(_, selectKeys) {
  //处理业务逻辑
  loading4.value = true;
  const departId =
    selectKeys.value && selectKeys.value.length > 0 ? selectKeys.value[0] : null;
  const res = await ksPayInfoByDepartId(departId);
  await setFieldsValueKs(res);
  if (res) {
    await setFieldsValueKs({ departId: res["departId"] });
  }
  loading4.value = false;
}

//表单提交事件
async function handleSubmit1() {
  try {
    loading1.value = true;
    let values = await validate();
    //提交表单
    await saveOrUpdateWxPayConfig(values, values.id != null);
    emit("success");
  } finally {
    loading1.value = false;
  }
}

//表单提交事件
async function handleSubmit2() {
  try {
    loading2.value = true;
    let values = await validateFp();
    //提交表单
    await saveOrUpdateWxFakePayConfig(values, values.id != null);
    emit("success");
  } finally {
    loading2.value = false;
  }
}

//表单提交事件
async function handleSubmit3() {
  try {
    loading3.value = true;
    let values = await validateDy();
    //提交表单
    await saveOrUpdateDyPayConfig(values, values.id != null);
    emit("success");
  } finally {
    loading3.value = false;
  }
}

//表单提交事件
async function handleSubmit4() {
  try {
    loading4.value = true;
    let values = await validateKs();
    //提交表单
    await saveOrUpdateKsPayConfig(values, values.id != null);
    emit("success");
  } finally {
    loading4.value = false;
  }
}
</script>
