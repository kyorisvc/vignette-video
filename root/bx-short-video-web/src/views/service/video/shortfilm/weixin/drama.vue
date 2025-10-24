<template>
  <div>
    <a-spin :spinning="loading">
      <!--引用表格-->
      <BasicTable @register="registerTable" @fetch-success="onFetchSuccess">
        <template #tableTitle>
          <a-button
            type="primary"
            preIcon="ant-design:plus-outlined"
            @click="handleCreate"
            >新增授权</a-button
          >
        </template>
        <!--操作栏-->
        <template #action="{ record }">
          <TableAction :actions="getTableAction(record)" />
        </template>
      </BasicTable>
    </a-spin>
    <!--消费记录-->
    <CategoryModal @register="registerModal" @success="handleSuccess" width="60%" />
  </div>
</template>

<script lang="ts" name="property-template" setup>
//ts语法
import { ref, unref } from "vue";
import { BasicTable, TableAction } from "/src/components/Table";
import CategoryModal from "./components/CategoryModal.vue";
import { useModal } from "/src/components/Modal";
import { columns, searchFormSchema } from "./category.data";
import { list, cancel, deleteById, test } from "./category.api";
import { useListPage } from "/@/hooks/system/useListPage";

const loading = ref(false);
const [registerModal, { openModal }] = useModal();
// 列表页面公共参数、方法
const { tableContext } = useListPage({
  designScope: "property-template",
  tableProps: {
    title: "授权管理",
    api: list,
    columns: columns,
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

function handleCreate() {
  openModal(true, { isUpdate: false });
}
/**
 * 编辑事件
 */
async function handleViewOrder(record) {
  openModal(true, { memberName: record.memberName });
}

function handleCancel(record) {
  loading.value = true;
  cancel(record.id)
    .then((res) => {
      reload();
    })
    .finally(() => {
      loading.value = false;
    });
}

function handleDelete(record) {
  loading.value = true;
  deleteById(record.id)
    .then(() => {
      reload();
    })
    .finally(() => {
      loading.value = false;
    });
}

function handleTest(record) {
  test().then((res) => {
    console.log("res=", res);
  });
}

/**
 * 成功回调
 */
async function handleSuccess() {
  reload();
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
      onClick: handleViewOrder.bind(null, record),
    },
    {
      label: "详情",
      onClick: handleTest.bind(null, record),
    },
    {
      label: "删除",
      popConfirm: {
        title: "确认删除该记录吗",
        confirm: handleDelete.bind(null, record),
      },
    },
    {
      label: "取消授权",
      popConfirm: {
        title: "确认取消该授权吗",
        confirm: handleCancel.bind(null, record),
      },
    },
  ];
}
</script>

<style scoped></style>
