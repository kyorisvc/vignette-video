<template>
  <div>
    <!--引用表格-->
    <a-spin :spinning="spinning">
      <BasicTable @register="registerTable" @fetch-success="onFetchSuccess">
        <template #paymentCode="{ text }">
          <TableImg
            :size="60"
            style="overflow: hidden"
            :simpleShow="true"
            :imgList="[text]"
          />
        </template>
        <template #withdrawAnnex="{ text }">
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

<script lang="ts" name="withdrawal-template" setup>
//ts语法
import { ref } from "vue";
import { BasicTable, TableAction, TableImg } from "/src/components/Table";
import CategoryModal from "./components/CategoryModal.vue";
import { useModal } from "/src/components/Modal";
import { columns, searchFormSchema } from "./category.data";
import { list, settlement } from "./category.api";
import { useListPage } from "/@/hooks/system/useListPage";

const spinning = ref(false);
const [registerModal, { openModal }] = useModal();
// 列表页面公共参数、方法
const { tableContext } = useListPage({
  designScope: "withdrawal-template",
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
const [registerTable, { reload }] = tableContext;

function handleSettlement(record) {
  // spinning.value = true;
  // settlement(record)
  //   .then(() => {
  //     reload();
  //   })
  //   .finally(() => {
  //     spinning.value = false;
  //   });
  openModal(true, { record });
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
  console.log("result=", result);
}
/**
 * 操作栏
 */
function getTableAction(record) {
  return [
    {
      label: "提现",
      ifShow: () => record.withdrawState == 1,
      onClick: handleSettlement.bind(null, record),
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
