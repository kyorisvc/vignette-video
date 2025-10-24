<template>
  <BasicModal v-bind="$attrs" @register="registerModal" destroyOnClose title="选择同步剧目" @ok="handleSubmit" :maskClosable="false">
    <!-- <BasicForm @register="registerForm" /> -->
    <BasicTable @register="registerTable" :rowSelection="rowSelection" />
  </BasicModal>
</template>
<script lang="ts" name="film-sync-scope" setup>
import { BasicModal, useModalInner } from "/src/components/Modal";
import { BasicTable } from "/@/components/Table";
import { dramaColumns } from "../category.data";
import { dramaSyncList } from "../category.api";
import { useListPage } from "/@/hooks/system/useListPage";

  // 获取emit
  const emit = defineEmits(['register', 'success']);
  // const { createMessage } = useMessage();

  //表单赋值
  const [registerModal, { setModalProps, closeModal }] = useModalInner(async (data) => {
    //重置表单
    await resetFields();
    setModalProps({ confirmLoading: false, minHeight: 80 });
    isUpdate.value = !!data?.isUpdate;
    //update-end---author:wangshuai ---date: 20230829 for：分类字典data.record为空报错------------
    if (data?.record) {
      //表单赋值
      await setFieldsValue({
        ...data.record,
      });
    }
  });

  // 表格设置
  const { tableContext } = useListPage({
    designScope: 'film-sync-scope',
    tableProps: {
      showTableSetting: false,
      useSearchForm: false,
      showActionColumn: false,
      api: dramaSyncList,
      columns: dramaColumns,
      size: 'small',
      rowSelection: { type: 'checkbox' }, //默认是 checkbox 多选，可以设置成 radio 单选
    },
  });
  // BasicTable绑定注册
  const [registerTable, {}, { rowSelection, selectedRowKeys }] = tableContext;

  async function handleSubmit() {
    try {
      setModalProps({ confirmLoading: true });
      await synchronous(selectedRowKeys.value);
      //关闭弹窗
      closeModal();
      //刷新列表(isUpdate:是否编辑;values:表单信息;expandedArr:展开的节点信息)
      emit('success');
    } finally {
      setModalProps({ confirmLoading: false });
    }
  }
</script>
