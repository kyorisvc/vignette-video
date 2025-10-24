<template>
  <div class="step1">
    <div class="step1-form">
      <a-spin :spinning="submitLoading">
        <BasicForm @register="register" :disabled="isDetail">
          <!-- 剧目海报 -->
          <template #dramaPoster="{ model, field }">
            <JUpload
              :max-count="1"
              v-model:value="model[field]"
              file-type="image"
              :data="{ custom: '1' }"
            ></JUpload>
            <span style="color: #999; font-size: 12px"
              >点击上传图片，支持JPG、PNG、JPEG，bmp，gif最多可支持1张，单个文件大小不超过10MB</span
            >
          </template>
          <!-- 推广海报 -->
          <template #promotionPoster="{ model, field }">
            <JUpload
              :max-count="1"
              v-model:value="model[field]"
              file-type="image"
              :data="{ custom: '1' }"
            ></JUpload>
            <span style="color: #999; font-size: 12px"
              >点击上传图片，支持JPG、PNG、JPEG，bmp，gif最多可支持1张，单个文件大小不超过10MB</span
            >
          </template>
          <!-- 演员信息 -->
          <template #actorInfo>
            <div
              style="height: 100px; display: flex; margin-bottom: 10px"
              v-for="(item, k) in actorList"
              :key="'actor-' + k"
            >
              <div>
                <JUpload
                  :max-count="1"
                  text="演员照片"
                  v-model:value="item['actorAvatar']"
                  file-type="image"
                  :data="{ custom: '1' }"
                ></JUpload>
              </div>
              <div style="flex-grow: 0.8">
                <div style="display: flex">
                  <a-input
                    v-model:value="item['actorName']"
                    placeholder="输入演员姓名"
                    style="border: 1px solid #eee"
                  />
                  <a-input
                    v-model:value="item['actorRole']"
                    placeholder="输入扮演角色"
                    style="border: 1px solid #eee; margin-left: 10px"
                  />
                  <a-button
                    v-if="actorList.length > 2 && actorList[k].actorName === ''"
                    type="text"
                    style="float: right; color: rgb(250, 158, 97)"
                    @click="removeItem(k)"
                  >
                    <Icon icon="ant-design:delete-filled"></Icon>
                  </a-button>
                </div>
                <div style="margin-top: 4px">
                  <InputTextArea
                    v-model:value="item['actorIntroduce']"
                    placeholder="输入演员简介"
                    :autosize="{ minRows: 3 }"
                    style="border: 1px solid #eee"
                  />
                </div>
              </div>
            </div>
            <a-button type="text" style="margin-top: 10px" @click="appendFormItem">
              <Icon icon="ant-design:plus-outlined"></Icon>
              继续添加
            </a-button>
          </template>
          <template #issuanceLicensePhoto="{ model, field }">
            <JUpload
              :max-count="1"
              v-model:value="model[field]"
              file-type="image"
              :data="{ custom: '1' }"
            ></JUpload>
            <span style="color: #999; font-size: 12px"
              >点击上传图片，支持JPG、PNG、JPEG，bmp，gif最多可支持1张，单个文件大小不超过10MB</span
            >
          </template>
          <template #costCommitmentLetter="{ model, field }">
            <JUpload
              :max-count="1"
              v-model:value="model[field]"
              file-type="image"
              :data="{ custom: '1' }"
            ></JUpload>
            <span style="color: #999; font-size: 12px"
              >点击上传模板文件，最多可支持1张，单个文件大小不超过10MB</span
            >
          </template>
          <template #licenseMaterial="{ model, field }">
            <JUpload
              :max-count="1"
              v-model:value="model[field]"
              file-type="image"
              :data="{ custom: '1' }"
            ></JUpload>
            <span style="color: #999; font-size: 12px"
              >点击上传图片，支持JPG、PNG、JPEG，bmp，gif最多可支持1张，单个文件大小不超过10MB</span
            >
          </template>
          <template #formFooter>
            <a-button
              type="error"
              preIcon="ant-design:left-outlined"
              @click="goback"
              class="mr-2"
            >
              放弃编辑
            </a-button>
            <a-button type="primary" @click="customSubmitFunc">
              下一步
              <Icon icon="ant-design:right-outlined"></Icon>
            </a-button>
          </template>
        </BasicForm>
      </a-spin>
    </div>
    <a-divider />
    <!-- <h3>说明</h3>
    <h4>转账到支付宝账户</h4>
    <p>
      如果需要，这里可以放一些关于产品的常见问题说明。如果需要，这里可以放一些关于产品的常见问题说明。如果需要，这里可以放一些关于产品的常见问题说明。
    </p> -->
  </div>
</template>
<script lang="ts">
import { defineComponent, ref, onMounted, toRaw } from "vue";
import { BasicForm, useForm } from "/@/components/Form";
import { step1Schemas } from "./data";
import { useRouter } from "vue-router";
import { Modal } from "ant-design-vue";
import { useMessage } from "/@/hooks/web/useMessage";
import { Select, Input, Divider } from "ant-design-vue";
import JUpload from "/@/components/Form/src/jeecg/components/JUpload/JUpload.vue";
import { Radio } from "ant-design-vue";
import { saveOrUpdateDrama, detail } from "../category.api";

export default defineComponent({
  components: {
    RadioGroup: Radio.Group,
    RadioButton: Radio.Button,
    Radio,
    JUpload,
    BasicForm,
    InputTextArea: Input.TextArea,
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
    const router = useRouter();
    const { createMessage } = useMessage();
    const submitLoading = ref(false);
    //组件个数
    const actorList = ref([
      { actorAvatar: "", actorName: "", actorRole: "", actorIntroduce: "" },
      { actorAvatar: "", actorName: "", actorRole: "", actorIntroduce: "" },
    ]);

    onMounted(() => {
      if (props.formId) {
        detail(props.formId).then((res) => {
          setFieldsValue(res);
          if (res["actorInfo"] && res["actorInfo"].length > 0) {
            actorList.value = res["actorInfo"];
          }
        });
      }
    });

    const [register, { validate, setFieldsValue, getFieldsValue }] = useForm({
      labelWidth: 200,
      schemas: step1Schemas,
      actionColOptions: {
        span: 14,
      },
      showResetButton: false,
      showSubmitButton: false,
      submitButtonOptions: {
        text: "下一步",
      },
      submitFunc: customSubmitFunc,
    });

    async function appendFormItem() {
      actorList.value.push({
        actorAvatar: "",
        actorName: "",
        actorRole: "",
        actorIntroduce: "",
      });
    }

    async function removeItem(k) {
      if (actorList.value.length < 2) {
        return;
      }
      actorList.value.splice(k, 1);
    }

    async function customSubmitFunc() {
      if (props.isDetail) {
        emit("next", getFieldsValue());
        return;
      }
      try {
        const check = actorList.value.filter((item) => {
          for (let key in item) {
            if (item.hasOwnProperty(key)) {
              if (item[key].length < 1) {
                return item;
              }
            }
          }
        });
        if (check && check.length > 0) {
          createMessage.error("请完善演员信息");
          return;
        }
        setFieldsValue({ actorInfo: actorList.value });
        const values = await validate();
        submitLoading.value = true;
        values["actorInfo"] = toRaw(actorList.value);
        values["id"] = props.formId ? props.formId : undefined;
        saveOrUpdateDrama(values, values["id"] != undefined).then(() => {
          emit("next", values);
        });
      } finally {
        submitLoading.value = false;
      }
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
      goback,
      appendFormItem,
      actorList,
      submitLoading,
      removeItem,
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
