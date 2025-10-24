<template>
  <div class="step1">
    <div class="step1-form">
      <a-spin :spinning="submitLoading">
        <BasicForm @register="register" :disabled="isDetail">
          <template #formFooter>
            <a-button type="error" @click="customResetFunc" class="mr-2">
              <Icon icon="ant-design:left-outlined"></Icon>
              上一步
            </a-button>
            <a-button type="primary" @click="customSubmitFunc" class="mr-2">
              下一步
              <Icon icon="ant-design:right-outlined"></Icon>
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
import { useRouter } from "vue-router";
import { Modal } from "ant-design-vue";
import { Select, Input, Divider } from "ant-design-vue";
import { useMessage } from "/@/hooks/web/useMessage";
import { BasicForm, useForm } from "/@/components/Form";
import { step2Schemas } from "./data";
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
    const { createMessage } = useMessage();
    const router = useRouter();
    const submitLoading = ref(false);
    const formData = ref({});

    onMounted(() => {
      if (props.formId) {
        detail(props.formId).then((res) => {
          formData.value = res;
          if (res["dramaAuthType"] === "1" && res["dramaAuthTimeStart"]) {
            res["dateRangeSelect"] =
              res["dramaAuthTimeStart"] + "," + res["dramaAuthTimeEnd"];
          }
          setFieldsValue(res);
        });
      }
    });

    const [register, { validate, setFieldsValue, getFieldsValue }] = useForm({
      labelWidth: 200,
      schemas: step2Schemas,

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
        if (tmp["dramaAuthType"] && tmp["dramaAuthType"] === "1") {
          if (!tmp["dateRangeSelect"]) {
            createMessage.error("请完善授权时间段");
            return;
          }
          const authDateStartAndEndArr = tmp["dateRangeSelect"].split(",");
          formData.value["dramaAuthTimeStart"] = authDateStartAndEndArr[0];
          formData.value["dramaAuthTimeEnd"] = authDateStartAndEndArr[1];
        }
        formData.value = { ...formData.value, ...tmp };
        submitLoading.value = true;
        saveOrUpdateDrama(formData.value, true)
          .then((res) => {
            emit("next", values);
          })
          .finally(() => {
            submitLoading.value = false;
          });
      } catch (error) {}
    }

    function goback() {
      Modal.confirm({
        title: "返回确认",
        content: "返回将会清空表单，确认放弃编辑吗?",
        closable: true,
        okText: "确定",
        cancelText: "取消",
        onOk: () => {
          router.go(-1);
        },
      });
    }

    return {
      register,
      customSubmitFunc,
      customResetFunc,
      submitLoading,
    };
  },
});
</script>
<style lang="less" scoped>
.step1 {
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
