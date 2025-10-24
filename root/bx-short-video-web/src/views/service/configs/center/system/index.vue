<template>
  <PageWrapper title="用户系统配置" contentBackground>
    <template #footer>
      <a-tabs v-model:activeKey="activeKey">
        <a-tab-pane key="1" tab="基础配置" />
        <a-tab-pane key="2" tab="平台配置" />
        <a-tab-pane key="3" tab="支付配置" />
      </a-tabs>
    </template>

    <BasicConfig v-if="activeKey === '1'" />
    <PlatformConfig v-if="activeKey === '2'" />
    <PayConfig v-if="activeKey === '3'" />
  </PageWrapper>
</template>

<script lang="ts" setup>
  import { ref } from 'vue';
  import { PageWrapper } from '/@/components/Page';
  import BasicConfig from './components/BasicConfig.vue';
  import PlatformConfig from './components/PlatformConfig.vue';
  import PayConfig from './components/PayConfig.vue';
  const activeKey = ref('1');
</script>
