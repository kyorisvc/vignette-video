<template>
  <BasicModal
    v-bind="$attrs"
    @register="registerModal"
    destroyOnClose
    title="选择同步剧目"
    @ok="handleSubmit"
    :maskClosable="false"
  >
    <BasicTable @register="registerTable" :rowSelection="rowSelection">
      <template #tableTitle>
        <h4>总集数：{{ statistics.total }}</h4>
        <h4>已同步：{{ statistics.syncCount }}</h4>
        <h4>未同步：{{ statistics.unSyncCount }}</h4>
      </template>
    </BasicTable>
  </BasicModal>
</template>
<script lang="ts" name="film-sync-scope" setup>
import { ref } from "vue";
import { BasicModal, useModalInner } from "/src/components/Modal";
import { BasicTable } from "/@/components/Table";
import { dramaColumns, searchFormSchema } from "../category.data";
import { dramaSyncList, synchronousStatistics, v3synchronous } from "../category.api";
import { useListPage } from "/@/hooks/system/useListPage";
import { useMessage } from "/@/hooks/web/useMessage";

// 获取emit
const emit = defineEmits(["register", "success"]);
const statistics = ref({
  total: 0,
  unSyncCount: 0,
  syncCount: 0,
});
const currentBaseVideoId = ref("");

const { createMessage } = useMessage();

//表单赋值
const [registerModal, { setModalProps, closeModal }] = useModalInner(async (data) => {
  //重置表单
  // await resetFields();
  setModalProps({ confirmLoading: false, minHeight: 80 });
  //update-end---author:wangshuai ---date: 20230829 for：分类字典data.record为空报错------------
  if (data?.record) {
    //表单赋值
    // await setFieldsValue({
    //   ...data.record,
    // });
  }
});

function beforeSearch(v) {
  if (v && v.baseVideoId) {
    currentBaseVideoId.value = v.baseVideoId;
    synchronousStatistics(v).then((res) => {
      statistics.value = res;
    });
  }
}

// 表格设置
const { tableContext } = useListPage({
  designScope: "film-sync-scope",
  tableProps: {
    showTableSetting: false,
    formConfig: {
      schemas: searchFormSchema,
    },
    showActionColumn: false,
    api: dramaSyncList,
    handleSearchInfoFn: beforeSearch,
    columns: dramaColumns,
    size: "small",
    rowSelection: { type: "checkbox" }, //默认是 checkbox 多选，可以设置成 radio 单选
  },
});

// BasicTable绑定注册
const [registerTable, { getSelectRows }, { rowSelection }] = tableContext;

async function handleSubmit() {
  try {
    const subDatas = await getSelectRows();
    // 同步状态2||1 代表已同步或者同步中
    const check = subDatas.filter(
      (item) => item.uploadStatus == "2" || item.uploadStatus == "1"
    );
    if (check && check.length > 0) {
      createMessage.error("选中内容包含已同步");
      return;
    }
    if (!currentBaseVideoId.value) {
      createMessage.error("请选择同步剧目");
      return;
    }

    setModalProps({ confirmLoading: true });
    await v3synchronous({ baseVideoId: currentBaseVideoId.value, vos: subDatas });
    //关闭弹窗
    closeModal();
    //刷新列表(isUpdate:是否编辑;values:表单信息;expandedArr:展开的节点信息)
    emit("success");
  } finally {
    setModalProps({ confirmLoading: false });
  }
}
</script>
