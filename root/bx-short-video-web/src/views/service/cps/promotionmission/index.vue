<template>
  <div>
    <!--引用表格-->
    <BasicTable @register="registerTable" @fetch-success="onFetchSuccess">
      <template #tableTitle>
        <a-button type="primary" preIcon="ant-design:plus-outlined" @click="handleCreate">创建任务</a-button>
        <a-button type="primary" preIcon="ant-design:plus-outlined" @click="handleCreateDesc">设置推广说明</a-button>
      </template>
      <template #dramaPoster="{ text }">
        <TableImg :size="60" style="overflow: hidden" :simpleShow="true" :imgList="[text]" />
      </template>
      <!--操作栏-->
      <template #action="{ record }">
        <TableAction :actions="getTableAction(record)" />
      </template>
    </BasicTable>
    <!--表单-->
    <CategoryModal @register="registerModal" @success="handleSuccess" width="60%" height="400px" />
    <PromotionModal @register="registerModal2" width="60%" height="600" />
  </div>
</template>

<script lang="ts" name="promotionmission-template" setup>
  //ts语法
  import { ref, unref } from 'vue';
  import { BasicTable, TableAction, TableImg } from '/src/components/Table';
  import CategoryModal from './components/CategoryModal.vue';
  import PromotionModal from './components/PromotionModal.vue';
  import { useModal } from '/src/components/Modal';
  import { columns, searchFormSchema } from './category.data';
  import { list, promotionIntroduce } from './category.api';
  import { useListPage } from '/@/hooks/system/useListPage';

  const [registerModal, { openModal }] = useModal();
  const [registerModal2, { openModal: openModal2 }] = useModal();
  // 列表页面公共参数、方法
  const { tableContext } = useListPage({
    designScope: 'promotionmission-template',
    tableProps: {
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
  const [registerTable, { reload, updateTableDataRecord }] = tableContext;

  function handleCreate() {
    openModal(true);
  }

  function handleCreateDesc() {
    promotionIntroduce().then((res) => {
      let data = null;
      if (res.records && res.records.length > 0) {
        data = res.records[0];
      }
      openModal2(true, { record: data });
    });
  }

  function handleEdit(record) {
    record.state = record.state + '';
    openModal(true, {
      record,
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
    console.log('result=', result);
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
      /*{
      label: "上传道具",
      onClick: handleUpload.bind(null, record),
    },
     {
      label: "详情",
      onClick: handleViewOrder.bind(null, record),
    },
    
    {
      label: "发布道具",
      popConfirm: {
        title: "确定发布",
        confirm: handleStartOrStop.bind(null, record),
      },
    }, */
    ];
  }
</script>

<style scoped></style>
