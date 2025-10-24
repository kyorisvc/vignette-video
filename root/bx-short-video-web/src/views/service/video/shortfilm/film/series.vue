<template>
  <div>
    <!--引用表格-->
    <BasicTable @register="registerTable" @edit-end="confirmEdit">
      <!--插槽:table标题-->
      <template #tableTitle>
        <!-- <a-button type="primary" preIcon="ant-design:plus-outlined" @click="handleCreate"
          >上传视频</a-button
        > -->
        <a-button type="primary" preIcon="ant-design:plus-outlined" @click="handleCreate"
          >添加剧集</a-button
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
    <CategoryModal @register="registerModal" width="60%" @success="handleSuccess" />
  </div>
</template>

<script lang="ts" name="system-category" setup>
//ts语法
import { BasicTable, TableAction, TableImg } from "/src/components/Table";
import CategoryModal from "./components/CategoryModal.vue";
import { useModal } from "/src/components/Modal";
import { useRoute } from "vue-router";
import { seriesColumns, seriesSearchFormSchema } from "./category.data";
import { series, seriesEdit, seriesDelById } from "./category.api";
import { useListPage } from "/@/hooks/system/useListPage";

const route = useRoute();

//字典model
const [registerModal, { openModal }] = useModal();
// 列表页面公共参数、方法
const { tableContext } = useListPage({
  designScope: "category-template",
  tableProps: {
    title: "剧集信息",
    api: series,
    beforeFetch: (v) => {
      v["id"] = route.query.id;
    },
    columns: seriesColumns,
    showActionColumn: true,
    actionColumn: {
      width: 180,
      fixed: "right",
    },
    formConfig: {
      schemas: seriesSearchFormSchema,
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
    record: {
      baseVideoName: route.query.name,
      baseFilmId: route.query.id,
    },
  });
}

/**
 * 成功回调
 */
async function handleSuccess() {
  await reload();
}

async function confirmEdit({ record }) {
  await seriesEdit(record);
}

async function handleDelete(record) {
  await seriesDelById(record.id);
  await reload();
}

/**
 * 操作栏
 */
function getTableAction(record) {
  return [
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
