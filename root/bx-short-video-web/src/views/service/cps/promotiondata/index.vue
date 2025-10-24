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

<script lang="ts" name="promotiondata-template" setup>
//ts语法
import { ref } from "vue";
import { BasicTable, TableAction, TableImg } from "/src/components/Table";
import CategoryModal from "./components/CategoryModal.vue";
import { useModal } from "/src/components/Modal";
import { columns, searchFormSchema } from "./category.data";
import { list, edit } from "./category.api";
import { useListPage } from "/@/hooks/system/useListPage";

const [registerModal] = useModal();
const spinning = ref(false);

// 列表页面公共参数、方法
const { tableContext } = useListPage({
  designScope: "promotiondata-template",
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

function handleEditStart(record) {
  spinning.value = true;
  record.state = 1;
  edit(record)
    .then(() => {
      reload();
    })
    .finally(() => {
      spinning.value = false;
    });
}

function handleEditStop(record) {
  spinning.value = true;
  record.state = 2;
  edit(record)
    .then(() => {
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
      label: "启用",
      ifShow: () => record.state == 2,
      popConfirm: {
        title: "确定启用",
        confirm: handleEditStart.bind(null, record),
      },
    },
    {
      label: "禁用",
      ifShow: () => record.state == 1,
      popConfirm: {
        title: "确定禁用",
        confirm: handleEditStop.bind(null, record),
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
