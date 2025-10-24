<template>
  <div>
    <!--引用表格-->
    <BasicTable @register="registerTable" @fetch-success="onFetchSuccess">
      <!--插槽:table标题-->
      <template #tableTitle>
        <!-- <a-button type="primary" preIcon="ant-design:plus-outlined" @click="handleCreate"
          >上传视频</a-button
        > -->
        <a-button
          type="primary"
          preIcon="ant-design:retweet-outlined"
          @click="handleSynchronous"
          :disabled="isSyncing"
          >同步至媒资</a-button
        >
      </template>
      <template #cover="{ text }">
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
    <!--弹窗-->
    <CategoryModal @register="registerModal" width="60%" @success="handleSuccess" />
    <SyncModal @register="registerSyncModal" width="60%" />
    <PreviewModal @register="registerPreviewModal" width="25%" max-height="50%" />
  </div>
</template>

<script lang="ts" name="system-category" setup>
//ts语法
import { ref } from "vue";
import { BasicTable, TableAction, TableImg } from "/src/components/Table";
import CategoryModal from "./components/CategoryModal.vue";
import PreviewModal from "./components/PreviewModal.vue";
import SyncModal from "./components/SyncModal.vue";
import { useModal } from "/src/components/Modal";
import { columns, searchFormSchema } from "./category.data";
import { list } from "./category.api";
import { useListPage } from "/@/hooks/system/useListPage";

const isSyncing = ref(false);

//字典model
const [registerModal, { openModal }] = useModal();
const [registerSyncModal, { openModal: openSyncModal }] = useModal();
const [registerPreviewModal, { openModal: openPreviewsModal }] = useModal();
// 列表页面公共参数、方法
const { tableContext } = useListPage({
  designScope: "category-template",
  tableProps: {
    title: "微信媒资",
    api: list,
    columns: columns,
    showActionColumn: true,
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
const [registerTable, { reload }] = tableContext;

/**
 * 新增事件
 */
function handleCreate() {
  openModal(true, {
    isUpdate: false,
  });
}

/**
 * 预览事件
 */
function handlePreview(record) {
  openPreviewsModal(true, {
    videoUrl: record.videoUrl,
  });
}

/**
 * 删除事件
 */
async function handleDelete(record) {
  // await deleteForeverById(record.id);
  await reload();
}

/**
 * 下载
 */
async function handleDownload(record) {
  window.location.href = record["videoUrl"];
}

/**
 * 成功回调
 */
async function handleSuccess() {
  await reload();
}

/**
 * 接口请求成功后回调
 */
function onFetchSuccess(result) {
  isSyncing.value = false;
  const tmp = result.items.find((item) => item.uploadStatus === "1");
  if (tmp) {
    isSyncing.value = true;
  }
}

function handleSynchronous() {
  openSyncModal(true);
}

/**
 * 操作栏
 */
function getTableAction(record) {
  return [
    {
      label: "下载",
      ifShow: record.videoUrl != null,
      onClick: handleDownload.bind(null, record),
    },
    {
      label: "预览",
      ifShow: record.videoUrl != null,
      onClick: handlePreview.bind(null, record),
    },
    {
      label: "删除",
      ifShow: record.auditingStatus != "1" && record.auditingStatus != "2",
      popConfirm: {
        title: "是否确认删除",
        confirm: handleDelete.bind(null, record),
      },
    },
  ];
}
</script>

<style scoped></style>
