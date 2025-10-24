<template>
  <div class="step3">
    <div class="step3-form">
      <a-spin :spinning="submitLoading">
        <BasicForm @register="register" :disabled="isDetail">
          <template #formFooter>
            <a-button @click="customResetFunc" class="mr-2">
              <Icon icon="ant-design:left-outlined"></Icon>
              上一步
            </a-button>
            <a-button
              type="primary"
              @click="customSubmitFunc"
              class="mr-2"
              v-if="!isDetail"
            >
              <Icon icon="ant-design:check-outlined"></Icon>
              确认创建
            </a-button>
          </template>
        </BasicForm>
      </a-spin>
    </div>
    <a-divider />
  </div>
</template>
<script lang="ts">
import { defineComponent, onMounted, ref } from "vue";
import { BasicForm, useForm } from "/@/components/Form";
import { step3Schemas } from "./data";
import { Select, Input, Divider } from "ant-design-vue";
import { saveOrUpdateDrama, detail } from "../category.api";
export default defineComponent({
  components: {
    BasicForm,
    [Select.name]: Select,
    ASelectOption: Select.Option,
    [Input.name]: Input,
    [Input.Group.name]: Input.Group,
    [Divider.name]: Divider,
  },
  emits: ["next"],
  props: {
    formId: "",
    isDetail: 0,
  },
  setup(props, { emit }) {
    const submitLoading = ref(false);
    const formData = ref({});

    onMounted(() => {
      if (props.formId) {
        detail(props.formId).then((res) => {
          formData.value = res;
          setFieldsValue(res);
        });
      }
    });

    const [register, { validate, setFieldsValue, getFieldsValue }] = useForm({
      labelWidth: 200,
      schemas: step3Schemas,
      actionColOptions: {
        span: 14,
      },
      showResetButton: false,
      showSubmitButton: false,
      resetButtonOptions: {
        text: "上一步",
      },
      submitButtonOptions: {
        text: "下一步",
      },
      resetFunc: customResetFunc,
      submitFunc: customSubmitFunc,
    });

    async function customResetFunc() {
      emit("prev");
    }

    async function customSubmitFunc() {
      const tmp = getFieldsValue();
      if (props.isDetail) {
        emit("next", tmp);
        return;
      }
      try {
        const values = await validate();
        formData.value = { ...formData.value, ...tmp };
        submitLoading.value = true;
        saveOrUpdateDrama(formData.value, true)
          .then(() => {
            emit("next", values);
          })
          .finally(() => {
            submitLoading.value = false;
          });
      } catch (error) {}
    }

    return { register, customSubmitFunc, customResetFunc, submitLoading };
  },
});
</script>
<style lang="less" scoped>
.step3 {
  &-form {
    width: 900px;
    margin: 0 auto;
  }

  h3 {
    margin: 0 0 12px;
    font-size: 16px;
    line-height: 32px;
    color: @text-color;
  }

  h4 {
    margin: 0 0 4px;
    font-size: 14px;
    line-height: 22px;
    color: @text-color;
  }

  p {
    color: @text-color;
  }
}

.pay-select {
  width: 20%;
}

.pay-input {
  width: 70%;
}
</style>
