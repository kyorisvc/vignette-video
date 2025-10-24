<template>
  <div>
    <!--引用表格-->
    <BasicTable @register="registerTable" @fetch-success="onFetchSuccess">
      <!--操作栏-->
      <template #action="{ record }">
        <TableAction :actions="getTableAction(record)" />
      </template>
    </BasicTable>
    <!--字典弹窗-->
    <CategoryModal @register="registerModal" @success="handleSuccess" />
  </div>
</template>

<script lang="ts" name="vip-recharge-template" setup>
//ts语法
import { ref, unref } from "vue";
import { BasicTable, TableAction } from "/src/components/Table";
import CategoryModal from "./components/CategoryModal.vue";
import { useModal } from "/src/components/Modal";
import { columns, searchFormSchema } from "./category.data";
import { list } from "./category.api";
import { useListPage } from "/@/hooks/system/useListPage";

const expandedRowKeys = ref([]);
//字典model
const [registerModal, { openModal }] = useModal();
// 列表页面公共参数、方法
const { tableContext } = useListPage({
  designScope: "vip-recharge-template",
  tableProps: {
    title: "VIP充值表",
    api: list,
    columns: columns,
    showActionColumn: false,
    showTableSetting: false,
    actionColumn: {
      width: 180,
    },
    formConfig: {
      schemas: searchFormSchema,
    },
    isTreeTable: false,
  },
});

//注册table数据
const [
  registerTable,
  { reload, updateTableDataRecord },
  { selectedRowKeys },
] = tableContext;

/**
 * 成功回调
 */
async function handleSuccess({ isUpdate, isSubAdd, values, expandedArr }) {
  if (isUpdate) {
    //编辑回调
    updateTableDataRecord(values.id, values);
  }
}

/**
 * 接口请求成功后回调
 */
function onFetchSuccess(result) {
  console.log("result=", result);
}

/**
 * 操作栏
 */
function getTableAction(record) {
  return [
    {
      label: "编辑",
      onClick: handleEdit.bind(null, record),
    },
    {
      label: "删除",
      popConfirm: {
        title: "确定删除吗?",
        confirm: handleDelete.bind(null, record),
      },
    },
    {
      label: "添加下级",
      onClick: handleAddSub.bind(null, { pid: record.id }),
    },
  ];
}
</script>

<style scoped></style>
