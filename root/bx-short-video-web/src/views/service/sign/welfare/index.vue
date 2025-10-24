<template>
  <div>
    <!--引用表格-->
    <BasicTable @register="registerTable">
      <!--操作栏-->
      <!--      <template #action="{ record }">-->
      <!--        <TableAction :actions="getTableAction(record)" />-->
      <!--      </template>-->
    </BasicTable>
    <!--消费记录-->
    <!--    <CategoryModal @register="registerModal" @success="handleSuccess" width="60%" />-->
  </div>
</template>

<script lang="ts" name="system-category" setup>
  //ts语法
  import { ref, unref } from 'vue';
  import { BasicTable } from '/src/components/Table';
  // import CategoryModal from './components/CategoryModal.vue';
  // import { useModal } from '/src/components/Modal';
  import { columns, searchFormSchema } from './category.data';
  import { list } from './category.api';
  import { useListPage } from '/@/hooks/system/useListPage';

  // const [registerModal, { openModal }] = useModal();
  // 列表页面公共参数、方法
  const { tableContext } = useListPage({
    designScope: 'category-template',
    tableProps: {
      title: '福利记录',
      api: list,
      columns: columns,
      showActionColumn: false,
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
  const [registerTable] = tableContext;

  /**
   * 操作栏
   */
  // function getTableAction(record) {
  //   return [
  //     {
  //       label: '编辑',
  //       onClick: handleEditSign.bind(null, record),
  //     },
  //   ];
  // }
  /**
   * 编辑事件
   */
  // async function handleEditSign(record) {
  //   openModal(true, { memberName: record.memberName });
  // }
</script>

<style scoped></style>
