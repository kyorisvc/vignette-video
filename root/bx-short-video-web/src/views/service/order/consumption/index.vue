<template>
  <div>
    <!--引用表格-->
    <BasicTable @register="registerTable" @fetch-success="onFetchSuccess">
      <!--操作栏-->
      <template #action="{ record }">
        <TableAction :actions="getTableAction(record)" />
      </template>
    </BasicTable>
    <!--字典弹窗-->
    <CategoryModal @register="registerModal" @success="handleSuccess" />
  </div>
</template>

<script lang="ts" name="system-category" setup>
  //ts语法
  import { ref, unref } from 'vue';
  import { BasicTable, TableAction } from '/src/components/Table';
  import CategoryModal from './components/CategoryModal.vue';
  import { useModal } from '/src/components/Modal';
  import { columns, searchFormSchema } from './category.data';
  import { list } from './category.api';
  import { useListPage } from '/@/hooks/system/useListPage';

  const expandedRowKeys = ref([]);
  //字典model
  const [registerModal, { openModal }] = useModal();
  // 列表页面公共参数、方法
  const { tableContext } = useListPage({
    designScope: 'category-template',
    tableProps: {
      title: '消费订单',
      api: list,
      columns: columns,
      showActionColumn: false,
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
  const [registerTable, { reload, updateTableDataRecord }, { selectedRowKeys }] = tableContext;

  /**
   * 接口请求成功后回调
   */
  function onFetchSuccess(result) {
    console.log('result=', result);

    // getDataByResult(result.items) && loadDataByExpandedRows();
  }
</script>

<style scoped></style>
