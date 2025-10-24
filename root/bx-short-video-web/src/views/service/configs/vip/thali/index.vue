<template>
  <div>
    <!--引用表格-->
    <BasicTable
      @register="registerTable"
      @fetch-success="onFetchSuccess"
      :rowSelection="rowSelection"
    >
      <!--插槽:table标题-->
      <template #tableTitle>
        <a-button type="primary" preIcon="ant-design:plus-outlined" @click="handleCreate">
          新增道具</a-button
        >
        <a-button
          type="primary"
          preIcon="ant-design:upload-outlined"
          @click="handleUploadMutiple"
        >
          批量上传道具</a-button
        >
      </template>
      <template #itemUrl="{ text }">
        <TableImg
          :size="60"
          style="overflow: hidden"
          :simpleShow="true"
          :imgList="[text]"
        />
      </template>
      <template #packageUrl="{ text }">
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
    <!--字典弹窗-->
    <CategoryModal @register="registerModal" @success="handleSuccess" height="700" />
  </div>
</template>

<script lang="ts" name="system-category" setup>
//ts语法
import { BasicTable, TableAction, TableImg } from "/src/components/Table";
import CategoryModal from "./components/CategoryModal.vue";
import { useModal } from "/src/components/Modal";
import { useMessage } from "/@/hooks/web/useMessage";
import { columns, searchFormSchema } from "./category.data";
import { list, deleteById, upload, publish } from "./category.api";
import { useListPage } from "/@/hooks/system/useListPage";

const { createMessage } = useMessage();
//字典model
const [registerModal, { openModal }] = useModal();
// 列表页面公共参数、方法
const { tableContext } = useListPage({
  designScope: "category-template",
  tableProps: {
    title: "分类字典",
    api: list,
    columns: columns,
    actionColumn: {
      width: 250,
    },
    formConfig: {
      schemas: searchFormSchema,
    },
    isTreeTable: false,
    rowSelection: { type: "checkbox" },
  },
});

//注册table数据
const [
  registerTable,
  { reload, updateTableDataRecord },
  { rowSelection, selectedRows, selectedRowKeys },
] = tableContext;

/**
 * 新增事件
 */
function handleCreate() {
  openModal(true, {
    isUpdate: false,
  });
}

function handleUploadMutiple() {
  console.log("selectedRows=", selectedRows);
  if (!selectedRows || selectedRows.value.length == 0) {
    createMessage.error("请指定操作对象");
    return;
  }
  // 检查状态
  const check = selectedRows.value.filter(
    (item) => item.upload_status == 0 || item.upload_status == 2
  );
  if (check && check.length > 0) {
    console.log(check);
    createMessage.error("请选择正确的上传对象状态");
    return;
  }
  // 上传
  const ids = selectedRowKeys.value.join(",");
  upload(ids).then(() => {
    reload();
  });
}

/**
 * 编辑事件
 */
async function handleEdit(record) {
  openModal(true, {
    record,
    isUpdate: true,
  });
}

/**
 * 删除事件
 */
async function handleDelete(record) {
  await deleteById(record.id);
  reload();
}

/**
 * 添加下级
 */
function handleDetail(record) {
  openModal(true, {
    record,
    isDetail: true,
  });
}
/**
 * 成功回调
 */
async function handleSuccess({ isUpdate, values }) {
  reload();
}

function handleUpload(record) {
  upload(record.id).then(() => {
    reload();
  });
}

function handlePublish(record) {
  publish(record.id).then(() => {
    reload();
  });
}

/**
 * 接口请求成功后回调
 */
function onFetchSuccess(result) {
  console.log("result=", result);

  // getDataByResult(result.items) && loadDataByExpandedRows();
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
      label: "详情",
      onClick: handleDetail.bind(null, record),
    },
    {
      label: "删除",
      popConfirm: {
        title: "确定删除吗?",
        confirm: handleDelete.bind(null, record),
      },
    },
    {
      label: "上传道具",
      popConfirm: {
        title: "确定上传吗?",
        confirm: handleUpload.bind(null, record),
      },
      ifShow: record.uploadStatus !== 2 && record.uploadStatus !== 0,
    },
    {
      label: "发布道具",
      popConfirm: {
        title: "确定发布吗?",
        confirm: handlePublish.bind(null, record),
      },
      ifShow:
        record.uploadStatus === 2 &&
        record.publishStatus !== 2 &&
        record.publishStatus !== 0,
    },
  ];
}
</script>

<style scoped></style>
