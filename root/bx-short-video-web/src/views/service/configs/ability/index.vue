<template>
  <div>
    <!--引用表格-->
    <BasicTable @register="registerTable" @fetch-success="onFetchSuccess">
      <!--插槽:table标题-->
      <template #tableTitle>
        <a-button type="primary" preIcon="ant-design:plus-outlined" @click="handleCreate"> 新增</a-button>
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
import { ref, unref } from 'vue';
import { BasicTable, TableAction } from '/src/components/Table';
import CategoryModal from './components/CategoryModal.vue';
import { useModal } from '/src/components/Modal';
import { columns, searchFormSchema } from './category.data';
import { list, deleteById } from './category.api';
import { useListPage } from '/@/hooks/system/useListPage';

const expandedRowKeys = ref([]);
//字典model
const [registerModal, { openModal }] = useModal();
// 列表页面公共参数、方法
const { tableContext } = useListPage({
  designScope: 'category-template',
  tableProps: {
    title: '分类字典',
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
const [registerTable, { reload, updateTableDataRecord }, { selectedRowKeys }] =
  tableContext;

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
  await deleteById(record.id)
  reload()
}

/**
 * 添加下级
 */
function handleCopyLink(record) {
  console.log("复制record中的链接地址到剪贴板,record:", record);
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
    } else {
      //新增子集
      //update-begin-author:liusq---date:20230411--for: [issue/4550]分类字典数据量过多会造成数据查询时间过长--- 
      if (isSubAdd) {
        await expandTreeNode(values.pid);
        //update-end-author:liusq---date:20230411--for: [issue/4550]分类字典数据量过多会造成数据查询时间过长--- 
      } else {
        expandedRowKeys.value = [];
        for (let key of unref(expandedArr)) {
          await expandTreeNode(key);
        }
      }
    }
  }
}

/**
 * 接口请求成功后回调
 */
function onFetchSuccess(result) {
  console.log("result=", result);

  // getDataByResult(result.items) && loadDataByExpandedRows();
}
/**
 * 根据已展开的行查询数据（用于保存后刷新时异步加载子级的数据）
 */

/**
 * 处理数据集
 */
function getDataByResult(result) {
  if (result && result.length > 0) {
    return result.map((item) => {
      //判断是否标记了带有子节点
      if (item['hasChild'] == '1') {
        let loadChild = { id: item.id + '_loadChild', name: 'loading...', isLoading: true };
        item.children = [loadChild];
      }
      return item;
    });
  }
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
    {
      label: '复制链接',
      onClick: handleCopyLink.bind(null, record),
    },
    {
      label: '删除',
      popConfirm: {
        title: '确定删除吗?',
        confirm: handleDelete.bind(null, record),
      },
    },

  ];
}
</script>

<style scoped></style>
