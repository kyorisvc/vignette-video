<template>
  <div>
    <!--引用表格-->
    <BasicTable @register="registerTable" @fetch-success="onFetchSuccess">
      <template #tableTitle>
        <a-button type="primary" preIcon="ant-design:plus-outlined" @click="handleCreate"
          >新增道具</a-button
        >
        <a-button type="primary" preIcon="ant-design:plus-outlined" @click="handleCreate"
          >批量发布</a-button
        >
      </template>
      <template #img="{ text }">
        <TableImg
          :size="60"
          style="overflow: hidden"
          :simpleShow="true"
          :imgList="[text]"
        />
      </template>
      <!--操作栏-->
      <template #action="{ record }">
        <TableAction :actions="getTableAction(record)" />
      </template>
    </BasicTable>
    <!--表单-->
    <CategoryModal
      @register="registerModal"
      @success="handleSuccess"
      width="60%"
      height="400px"
    />
  </div>
</template>

<script lang="ts" name="property-template" setup>
//ts语法
import { ref, unref } from "vue";
import { BasicTable, TableAction, TableImg } from "/src/components/Table";
import CategoryModal from "./components/CategoryModal.vue";
import { useModal } from "/src/components/Modal";
import { columns, searchFormSchema } from "./category.data";
import { list, upload } from "./category.api";
import { useListPage } from "/@/hooks/system/useListPage";

const [registerModal, { openModal }] = useModal();
// 列表页面公共参数、方法
const { tableContext } = useListPage({
  designScope: "property-template",
  tableProps: {
    title: "道具管理",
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
  openModal(true);
}

function handleEdit(record) {
  openModal(true, {
    record,
    isUpdate: true,
  });
}
function handleUpload(record) {
  upload(record.id).then((res) => {
    console.log(res);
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
      onClick: handleEdit.bind(null, record),
    },
    {
      label: "上传道具",
      onClick: handleUpload.bind(null, record),
    },
    /* {
      label: "详情",
      onClick: handleViewOrder.bind(null, record),
    },
    
    {
      label: "发布道具",
      popConfirm: {
        title: "确定发布",
        confirm: handleStartOrStop.bind(null, record),
      },
    }, */
  ];
}
</script>

<style scoped></style>
