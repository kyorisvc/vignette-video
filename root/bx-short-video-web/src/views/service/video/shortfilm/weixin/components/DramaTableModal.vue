<template>
  <BasicModal
    @register="registerModal"
    destroyOnClose
    title="选择已有剧目"
    @ok="handleSubmit"
    width="45%"
  >
    <BasicTable @register="registerTable" :rowSelection="rowSelection"> </BasicTable>
  </BasicModal>
</template>

<script lang="ts" name="drama-choice-scope" setup>
import { toRaw } from "vue";
import { BasicModal, useModalInner } from "/src/components/Modal";
import { dramaOptions } from "../category.api";
import { choiceColumns } from "../category.data";
import { BasicTable, useTable } from "/@/components/Table";

const emit = defineEmits(["register", "success"]);
// 筛选表格设置
const [registerTable, { getSelectRows }] = useTable({
  showTableSetting: false,
  columns: choiceColumns,
  showActionColumn: false,
  useSearchForm: false,
  size: "small",
  api: dramaOptions,
  rowKey: "id",
  rowSelection: { type: "radio" },
});

//表单赋值
const [registerModal, { setModalProps, closeModal }] = useModalInner();

//表单提交事件
async function handleSubmit() {
  try {
    const data =
      getSelectRows() && getSelectRows().length > 0 ? getSelectRows()[0] : null;
    //关闭弹窗
    closeModal();
    //刷新列表(isUpdate:是否编辑;values:表单信息;expandedArr:展开的节点信息)
    emit("success", toRaw(data));
  } finally {
    setModalProps({ confirmLoading: false });
  }
}
</script>
