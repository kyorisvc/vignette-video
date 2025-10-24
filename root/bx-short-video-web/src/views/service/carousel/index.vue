<template>
  <div>
    <!--引用表格-->
    <BasicTable @register="registerTable">
      <!-- 新增轮播-->
      <template #tableTitle>
        <a-button type="primary" @click="handleAdd"> 新增轮播 </a-button>
      </template>
      <!--操作栏-->
      <template #action="{ record }">
        <TableAction :actions="getTableAction(record)" />
      </template>
    </BasicTable>
    <!--新增轮播-->
    <CategoryModal @register="registerModal" @success="handleSuccess" width="60%" />
  </div>
</template>

<script lang="ts" name="system-category" setup>
  //ts语法
  import { BasicTable, TableAction } from '@/components/Table';
  import CategoryModal from './components/CategoryModal.vue';
  import { useModal } from '@/components/Modal';
  import { columns, searchFormSchema } from './category.data';
  import { list, deleteById } from './category.api';
  import { useListPage } from '/@/hooks/system/useListPage';

  const [registerModal, { openModal }] = useModal();
  // 列表页面公共参数、方法
  const { tableContext } = useListPage({
    designScope: 'category-template',
    tableProps: {
      title: '轮播管理',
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
  const [registerTable, { reload }] = tableContext;

  /**
   * 成功回调
   */
  function handleSuccess() {
    reload();
  }

  /**
   * 操作栏
   */
  function getTableAction(record) {
    return [
      {
        label: '编辑',
        onClick: handleEdit.bind(null, record),
      },
      {
        label: '详情',
        onClick: handleDetail.bind(null, record),
      },
      {
        label: '删除',
        onClick: handleDel.bind(null, record),
      },
    ];
  }

  /**
   * 编辑事件
   */
  async function handleEdit(record) {
    openModal(true, { record, isUpdate: true });
  }

  function handleAdd() {
    openModal(true, { isUpdate: false });
  }

  async function handleDel(record) {
    const res = await deleteById({ id: record.id });
    if (res == '删除成功') {
      handleSuccess();
    }
  }
  function handleDetail(record) {
    openModal(true, { record, isDetail: true });
  }
</script>

<style scoped></style>
