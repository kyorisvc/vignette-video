<template>
  <BasicModal
    v-bind="$attrs"
    @register="registerModal"
    destroyOnClose
    title="选择已审核通过剧集"
    @ok="handleSubmit"
  >
    <BasicTable @register="registerTable" :rowSelection="rowSelection"></BasicTable>
  </BasicModal>
</template>
<script lang="ts" setup>
import { toRaw, ref } from "vue";
import { BasicModal, useModalInner } from "/src/components/Modal";
import { BasicTable } from "/src/components/Table";
import { replace, aviableReplace } from "../category.api";
import { replaceColumns } from "../category.data";
import { useListPage } from "/@/hooks/system/useListPage";
// 获取emit
const emit = defineEmits(["register", "success"]);
const id = ref("");
const name = ref("");
const mediaId = ref("");
const dramaId = ref("");

const [registerModal, { setModalProps, closeModal }] = useModalInner(async (data) => {
  name.value = data?.name;
  id.value = data?.id;
  mediaId.value = data?.mediaId;
  dramaId.value = data?.dramaId;
});

// 列表页面公共参数、方法
const { tableContext } = useListPage({
  designScope: "drama-series",
  tableProps: {
    title: "已审核剧集",
    columns: replaceColumns,
    useSearchForm: false,
    showTableSetting: false,
    showActionColumn: false,
    api: aviableReplace,
    beforeFetch: (v) => {
      v["name"] = name.value;
      v["id"] = id.value;
    },
    actionColumn: {
      width: 250,
    },
    rowSelection: { type: "radio" },
  },
});

//注册table数据
const [registerTable, {}, { rowSelection, selectedRows }] = tableContext;

//表单提交事件
async function handleSubmit() {
  try {
    const selectRows = toRaw(selectedRows.value);
    if (!selectRows || mediaId.value === selectRows[0]["mediaId"]) {
      return;
    }
    const data = {
      dramaId: dramaId.value,
      oldMediaId: mediaId.value,
      newMediaId: selectRows[0]["mediaId"],
    };
    setModalProps({ confirmLoading: true });
    //提交表单
    await replace(data);
    closeModal();
    emit("success");
  } finally {
    setModalProps({ confirmLoading: false });
  }
}
</script>
