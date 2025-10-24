<template>
  <div>
    <!--引用表格-->
    <BasicTable @register="registerTable">
      <!-- 新增商品-->
      <template #tableTitle>
        <a-button type="primary" @click="handleAdd"> 新增商品 </a-button>
      </template>
      <!--操作栏-->
      <template #action="{ record }">
        <TableAction :actions="getTableAction(record)" />
      </template>
    </BasicTable>
    <!--消费记录-->
    <CategoryModal @register="registerModal" @success="handleSuccess" width="60%" />
  </div>
</template>

<script lang="ts" name="system-category" setup>
  //ts语法
  import { BasicTable, TableAction } from '/src/components/Table';
  import CategoryModal from './components/CategoryModal.vue';
  import { useModal } from '/src/components/Modal';
  import { columns, searchFormSchema } from './category.data';
  import { deleteById, list } from './category.api';
  import { useListPage } from '/@/hooks/system/useListPage';

  const [registerModal, { openModal }] = useModal();
  // 列表页面公共参数、方法
  const { tableContext } = useListPage({
    designScope: 'category-template',
    tableProps: {
      title: '商品设置',
      api: list,
      columns: columns,
      actionColumn: {
        width: 180,
      },
      formConfig: {
        schemas: searchFormSchema,
      },
      // isTreeTable: false,
    },
  });

  //注册table数据
  const [registerTable, { reload }] = tableContext;

  /**
   * 操作栏
   */
  function getTableAction(record) {
    return [
      {
        label: '编辑',
        onClick: handleEditGoods.bind(null, record),
      },
      {
        label: '删除',
        onClick: handleDelGoods.bind(null, record),
      },
    ];
  }

  function handleSuccess() {
    reload();
  }
  /**
   * 编辑事件
   */
  async function handleEditGoods(record) {
    openModal(true, { isUpdate: true, record });
  }

  async function handleAdd() {
    openModal(true, { isUpdate: false });
  }
  async function handleDelGoods(record) {
    const res = await deleteById(record.id);
    if (res == '删除成功!') {
      handleSuccess();
    }
  }
</script>

<style scoped></style>
