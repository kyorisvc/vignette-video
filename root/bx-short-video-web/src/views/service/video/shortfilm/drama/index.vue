<template>
  <div>
    <!--引用表格-->
    <BasicTable @register="registerTable" @fetch-success="onFetchSuccess">
      <!--插槽:table标题-->
      <template #tableTitle>
        <a-button type="primary" preIcon="ant-design:plus-outlined" @click="handleCreate"
          >关联剧目</a-button
        >
        <!-- <a-button
          type="primary"
          preIcon="ant-design:retweet-outlined"
          :loading="syncLoading"
          @click="handleSync"
          >同步媒资</a-button
        > -->
      </template>
      <template #img="{ text }">
        <TableImg
          :size="60"
          :simpleShow="true"
          :imgList="[text]"
          style="overflow: hidden"
        />
      </template>
      <!--操作栏-->
      <template #action="{ record }">
        <TableAction
          :actions="getTableAction(record)"
          :dropDownActions="getTableActionDrop(record)"
        />
      </template>
    </BasicTable>
    <CategoryModal @register="registerModal" @success="handleSuccess" />
  </div>
</template>

<script lang="ts" name="drama-admin-scope" setup>
//ts语法
import { ref } from "vue";
import { BasicTable, TableAction, TableImg } from "/src/components/Table";
import CategoryModal from "./components/CategoryModal.vue";
import { useModal } from "/src/components/Modal";
import { columns, searchFormSchema } from "./category.data";
import {
  list,
  synchronous,
  deleteById,
  mediaDramaArraign,
  mediaDramaArraignAgain,
} from "./category.api";
import { useRouter } from "vue-router";
import { useListPage } from "/@/hooks/system/useListPage";
import { useMessage } from "/@/hooks/web/useMessage";

const router = useRouter();
const syncLoading = ref(false);
const { createConfirm } = useMessage();

//字典model
const [registerModal, { openModal }] = useModal();
// 列表页面公共参数、方法
const { tableContext } = useListPage({
  designScope: "drama-admin-scope",
  tableProps: {
    title: "微信剧目",
    api: list,
    columns: columns,
    actionColumn: {
      width: 180,
      fixed: "right",
    },
    formConfig: {
      schemas: searchFormSchema,
    },
    isTreeTable: false,
  },
});

//注册table数据
const [registerTable, { reload, updateTableDataRecord }] = tableContext;

/**
 * 新增事件
 */
function handleCreate() {
  // router.push({ path: "/service/video/shortfilm/drama/steps" });
  openModal(true);
}

/**
 * 编辑事件
 */
function handleEdit(record) {
  router.push({
    path: "/service/video/shortfilm/drama/steps",
    query: { id: record.id },
  });
}
/**
 * 详情事件
 */
function handleDetail(record) {
  router.push({
    path: "/service/video/shortfilm/drama/steps",
    query: { id: record.id, isDetail: 1 },
  });
}

/**
 * 删除事件
 */
async function handleDelete(record) {
  createConfirm({
    title: "删除确认",
    okText: "就要删除",
    iconType: "warning",
    content:
      "该操作将导致剧目下架并无法被搜索，并且该操作无法恢复，在用户端或管理端都无法再见到该剧目，请再次确认执行删除操作",
    onOk: async () => {
      await deleteById(record.id);
      reload();
    },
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
  // getDataByResult(result.items) && loadDataByExpandedRows();
}

function handleSync() {
  syncLoading.value = true;
  synchronous()
    .then(() => {
      reload();
    })
    .finally(() => {
      syncLoading.value = false;
    });
}

/**
 * 提交腾讯审核
 */
function handleSubmit2QQ(record) {
  mediaDramaArraign(record.id).then((res) => {
    console.log(res);
  });
}

function handleSubmit2QQAgain(record) {
  mediaDramaArraignAgain(record.id).then((res) => {
    console.log(res);
  });
}

/**
 * 操作栏
 */
function getTableAction(record) {
  return [
    {
      label: "剧集",
      onClick: () => {
        router.push({
          path: "/service/video/shortfilm/drama/episode",
          query: {
            id: record.id,
            dramaId: record.dramaId,
            auditingStatus: record.auditingStatus,
          },
        });
      },
    },
    {
      label: "编辑",
      onClick: handleEdit.bind(null, record),
    },
  ];
}
function getTableActionDrop(record) {
  return [
    {
      label: record.auditingStatus === "3" ? "重新提审" : "提交腾讯审核",
      ifShow: record.auditingStatus !== "2" && record.auditingStatus !== "1",
      onClick: handleSubmit2QQ.bind(null, record),
    },
    {
      label: "更新审核",
      ifShow: record.auditingStatus === "2",
      onClick: handleSubmit2QQAgain.bind(null, record),
    },
    {
      label: "详情",
      onClick: handleDetail.bind(null, record),
    },
    {
      label: "删除",
      popConfirm: {
        title: `此操作不可恢复，请谨慎操作！确定删除吗？`,
        confirm: handleDelete.bind(null, record),
      },
    },
  ];
}
</script>

<style scoped></style>
