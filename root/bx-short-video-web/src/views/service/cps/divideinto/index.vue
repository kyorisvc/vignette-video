<template>
  <div>
    <!--引用表格-->
    <a-spin :spinning="spinning">
      <BasicTable @register="registerTable" @fetch-success="onFetchSuccess">
        <template #tableTitle>
          <a-button type="primary" @click="handleSettlementBatch">全部结算</a-button>
        </template>
        <!--操作栏-->
        <template #action="{ record }">
          <TableAction :actions="getTableAction(record)" />
        </template>
      </BasicTable>
    </a-spin>
    <!--表单-->
    <CategoryModal
      @register="registerModal"
      @success="handleSuccess"
      width="60%"
      height="400px"
    />
  </div>
</template>

<script lang="ts" name="property-template" setup>
//ts语法
import { ref, toRefs } from "vue";
import { BasicTable, TableAction } from "/src/components/Table";
import CategoryModal from "./components/CategoryModal.vue";
import { useModal } from "/src/components/Modal";
import { columns, searchFormSchema } from "./category.data";
import { list, settlement, settlementAll } from "./category.api";
import { useListPage } from "/@/hooks/system/useListPage";
import { useMessage } from "/@/hooks/web/useMessage";

const spinning = ref(false);
const datas = ref([]);
const [registerModal, { openModal }] = useModal();
const { createConfirm } = useMessage();
// 列表页面公共参数、方法
const { tableContext } = useListPage({
  designScope: "property-template",
  tableProps: {
    api: list,
    columns: columns,
    actionColumn: {
      width: 180,
    },
    formConfig: {
      schemas: searchFormSchema,
    },
    showIndexColumn: true,
  },
});

//注册table数据
const [registerTable, { reload, updateTableDataRecord }] = tableContext;

function handleSettlement(record) {
  spinning.value = true;
  settlement([record.id])
    .then((_) => {
      reload();
    })
    .finally(() => {
      spinning.value = false;
    });
}

/**
 * 成功回调
 */
async function handleSuccess() {
  reload();
}

function handleSettlementBatch() {
  createConfirm({
    title: "确认",
    content: `确定结算当前所有未结算条目吗？`,
    iconType: "warning",
    onOk: () => {
      spinning.value = true;
      settlementAll()
        .then(() => {
          reload();
        })
        .finally(() => {
          spinning.value = false;
        });
    },
  });
}

/**
 * 接口请求成功后回调
 */
function onFetchSuccess(result) {
  datas.value = result.items;
}
/**
 * 操作栏
 */
function getTableAction(record) {
  return [
    {
      label: "结算",
      ifShow: () => record.settleAccountsState == 2,
      popConfirm: {
        title: "确定结算",
        confirm: handleSettlement.bind(null, record),
      },
    },
    /* {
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
