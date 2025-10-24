<template>
  <div>
    <!--引用表格-->
    <BasicTable @register="registerTable" @fetch-success="onFetchSuccess">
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
  import { ref, unref } from 'vue';
  import { BasicTable, TableAction } from '/src/components/Table';
  import CategoryModal from './components/CategoryModal.vue';
  import { useModal } from '/src/components/Modal';
  import { columns, searchFormSchema } from './category.data';
  import { list, changeStatusById, orderPayRechargeList } from './category.api';
  import { useListPage } from '/@/hooks/system/useListPage';

  const [registerModal, { openModal }] = useModal();
  // 列表页面公共参数、方法
  const { tableContext } = useListPage({
    designScope: 'category-template',
    tableProps: {
      title: '会员管理',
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
  const [registerTable, { reload, updateTableDataRecord }, { selectedRowKeys }] = tableContext;

  /**
   * 编辑事件
   */
  async function handleViewOrder(record) {
    openModal(true, { memberName: record.memberName });
  }

  /**
   * 添加下级
   */
  async function handleStartOrStop(record) {
    await changeStatusById(record.id);
    reload();
  }
  /**
   * 成功回调
   */
  async function handleSuccess({ isUpdate, isSubAdd, values, expandedArr }) {
    if (isUpdate) {
      //编辑回调
      updateTableDataRecord(values.id, values);
    } else {
      if (!values['pid']) {
        //新增根节点
        reload();
      }
    }
  }

  /**
   * 接口请求成功后回调
   */
  function onFetchSuccess(result) {
    console.log('result=', result);
  }
  /**
   * 操作栏
   */
  function getTableAction(record) {
    return [
      {
        label: '消费记录',
        onClick: handleViewOrder.bind(null, record),
      },
      {
        label: record.memberStatus == '1' ? '停用' : '启用',
        popConfirm: {
          title: record.memberStatus == '1' ? '确定停用' : '确定启用',
          confirm: handleStartOrStop.bind(null, record),
        },
      },
    ];
  }
</script>

<style scoped></style>
