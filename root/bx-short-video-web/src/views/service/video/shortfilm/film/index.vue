<template>
  <div>
    <!--引用表格-->
    <BasicTable @register="registerTable" @fetch-success="onFetchSuccess">
      <!--插槽:table标题-->
      <template #tableTitle>
        <!-- <a-button type="primary" preIcon="ant-design:plus-outlined" @click="handleCreate"
          >上传视频</a-button
        > -->
        <a-button type="primary" preIcon="ant-design:plus-outlined" @click="handleCreate"
          >创建剧目</a-button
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
    <!--弹窗-->
    <DramaModal @register="registerModal" width="60%" @success="handleSuccess" />
    <CategoryModal
      @register="registerCategoryModal"
      width="60%"
      @success="handleSuccess"
    />
  </div>
</template>

<script lang="ts" name="system-category" setup>
//ts语法
import { ref } from "vue";
import { BasicTable, TableAction, TableImg } from "/src/components/Table";
import DramaModal from "./components/DramaModal.vue";
import CategoryModal from "./components/CategoryModal.vue";
import { useRouter } from "vue-router";
import { useModal } from "/src/components/Modal";
import { columns, searchFormSchema } from "./category.data";
import { list, detailById } from "./category.api";
import { useListPage } from "/@/hooks/system/useListPage";

const router = useRouter();
const isSyncing = ref(false);

//字典model
const [registerModal, { openModal }] = useModal();
const [registerCategoryModal, { openModal: openSyncModal }] = useModal();
// 列表页面公共参数、方法
const { tableContext } = useListPage({
  designScope: "category-template",
  tableProps: {
    title: "剧目信息",
    api: list,
    columns: columns,
    showActionColumn: true,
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

function handleEdit(record) {
  detailById(record.id).then((res) => {
    openModal(true, { record: res });
  });
}

function handleSeries(record) {
  router.push({
    path: "/service/video/shortfilm/film/series",
    query: { id: record.id, name: record.baseVideoName },
  });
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
      label: "剧集管理",
      onClick: handleSeries.bind(null, record),
    },
  ];
}
</script>

<style scoped></style>
