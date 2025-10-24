<template>
  <div>
    <!--引用表格-->
    <BasicTable @register="registerTable" @fetch-success="onFetchSuccess">
      <!--插槽:table标题-->
      <template #tableTitle>
        <a-button type="primary" preIcon="ant-design:plus-outlined" @click="handleCreate">
          新增</a-button
        >
        <!-- <a-dropdown v-if="selectedRowKeys.length > 0">
          <template #overlay>
            <a-menu>
              <a-menu-item key="1" @click="batchHandleDelete">
                <Icon icon="ant-design:delete-outlined"></Icon>
                删除
              </a-menu-item>
            </a-menu>
          </template>
          <a-button>批量操作
            <Icon icon="ant-design:down-outlined"></Icon>
          </a-button>
        </a-dropdown> -->
      </template>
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
import { BasicTable, TableAction } from "/src/components/Table";
import CategoryModal from "./components/CategoryModal.vue";
import { useModal } from "/src/components/Modal";
import { columns, searchFormSchema } from "./category.data";
import { list, deleteById } from "./category.api";
import { useListPage } from "/@/hooks/system/useListPage";
import { useMessage } from "/@/hooks/web/useMessage";

const { createMessage } = useMessage();
//字典model
const [registerModal, { openModal }] = useModal();
// 列表页面公共参数、方法
const { tableContext } = useListPage({
  designScope: "category-template",
  tableProps: {
    title: "分类字典",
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

/**
 * 新增事件
 */
function handleCreate() {
  openModal(true, {
    isUpdate: false,
  });
}

/**
 * 编辑事件
 */
async function handleEdit(record) {
  openModal(true, {
    record,
    isUpdate: true,
  });
}

/**
 * 删除事件
 */
async function handleDelete(record) {
  await deleteById(record.id);
  reload();
}

/**
 * 拷贝
 * @param record
 */
async function handleCopy(record) {
  await navigator.clipboard.writeText(record.protocolUrl);
  createMessage.success("已复制到剪贴板");
}

/**
 * 成功回调
 */
async function handleSuccess({ isUpdate, values }) {
  if (isUpdate) {
    //编辑回调
    updateTableDataRecord(values.id, values);
  } else {
    if (!values["pid"]) {
      //新增根节点
      reload();
    }
  }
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
      label: "编辑",
      onClick: handleEdit.bind(null, record),
    },
    {
      label: "复制链接",
      onClick: handleCopy.bind(null, record),
    },
    {
      label: "删除",
      popConfirm: {
        title: "确定删除吗?",
        confirm: handleDelete.bind(null, record),
      },
    },
  ];
}
</script>

<style scoped></style>
