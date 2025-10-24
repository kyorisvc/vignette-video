<template>
  <BasicModal
    v-bind="$attrs"
    @register="registerModal"
    destroyOnClose
    title="消费记录"
    @ok="handleSubmit"
  >
    <BasicTable @register="registerTable" />
  </BasicModal>
</template>
<script lang="ts" setup>
import { ref, computed, unref } from "vue";
import { BasicModal, useModalInner } from "/src/components/Modal";
import { BasicForm, useForm } from "/src/components/Form";
import { orderDetailColumns } from "../category.data";
import { orderPayRechargeList } from "../category.api";
import { BasicTable, useTable } from "/@/components/Table";

const memberName = ref("");

//表单配置
const [registerTable, { reload }] = useTable({
  api: orderPayRechargeList,
  columns: orderDetailColumns,
  bordered: true,
  useSearchForm: false,
  immediate: false,
  showActionColumn: false,
  showTableSetting: false,
  maxHeight: 450,
  beforeFetch: () => {
    return { memberName: memberName.value };
  },
});

//表单赋值
const [registerModal, { setModalProps, closeModal }] = useModalInner(async (data) => {
  memberName.value = data.memberName;
  await reload();
});

//表单提交事件
async function handleSubmit() {
  closeModal();
}
</script>
