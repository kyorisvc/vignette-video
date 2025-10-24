<template>
  <PageWrapper
    title="剧目信息完善"
    contentBackground
    content="分步骤完成剧目信息创建"
    contentClass="p-4"
  >
    <div class="step-form-form">
      <a-steps :current="current">
        <a-step title="剧目信息" :status="initSetp2 ? 'finish' : ''" />
        <a-step title="短剧设置" :status="initSetp3 ? 'finish' : ''" />
        <a-step title="短剧详情" :status="initSetp4 ? 'finish' : ''" />
        <a-step title="设置完成" />
      </a-steps>
    </div>
    <div class="mt-5">
      <Step1
        @next="handleStep1Next"
        v-show="current === 0"
        :form-id="formId"
        :isDetail="isDetail"
      />
      <Step2
        @prev="handleStepPrev"
        @next="handleStep2Next"
        :form-id="formId"
        :isDetail="isDetail"
        v-show="current === 1"
        v-if="initSetp2"
      />
      <Step3
        @prev="handleStepPrev"
        @next="handleStep3Next"
        :form-id="formId"
        :isDetail="isDetail"
        v-show="current === 2"
        v-if="initSetp3"
      />
      <Step4
        v-show="current === 3"
        @redo="handleRedo"
        v-if="initSetp4"
        :form-id="formId"
        :isDetail="isDetail"
      />
    </div>
  </PageWrapper>
</template>
<script lang="ts">
import { defineComponent, ref, reactive, toRefs } from "vue";
import Step1 from "./Step1.vue";
import Step2 from "./Step2.vue";
import Step3 from "./Step3.vue";
import Step4 from "./Step4.vue";
import { PageWrapper } from "/@/components/Page";
import { Steps } from "ant-design-vue";
import { useRouter } from "vue-router";

export default defineComponent({
  name: "FormStepPage_index",
  components: {
    Step1,
    Step2,
    Step3,
    Step4,
    PageWrapper,
    [Steps.name]: Steps,
    [Steps.Step.name]: Steps.Step,
  },
  setup() {
    const router = useRouter();
    const current = ref(0);
    const formId = router.currentRoute.value.query.id;
    const isDetail = router.currentRoute.value.query.isDetail;

    const state = reactive({
      initSetp2: false,
      initSetp3: false,
      initSetp4: false,
    });

    function handleStep1Next(step1Values: any) {
      current.value++;
      state.initSetp2 = true;
    }

    function handleStepPrev() {
      current.value--;
    }

    function handleStep2Next(step2Values: any) {
      current.value++;
      state.initSetp3 = true;
    }

    function handleStep3Next(step3Values: any) {
      current.value++;
      state.initSetp4 = true;
    }

    function handleRedo() {
      current.value = 0;
      state.initSetp2 = false;
      state.initSetp3 = false;
      state.initSetp4 = false;
    }

    return {
      current,
      formId,
      isDetail,
      handleStep1Next,
      handleStep2Next,
      handleStep3Next,
      handleRedo,
      handleStepPrev,
      ...toRefs(state),
    };
  },
});
</script>
<style lang="less" scoped>
.step-form-content {
  padding: 24px;
  background-color: @component-background;
}

.step-form-form {
  width: 750px;
  margin: 0 auto;
}
</style>
