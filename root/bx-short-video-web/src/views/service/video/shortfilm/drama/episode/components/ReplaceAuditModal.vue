<template>
  <BasicModal
    v-bind="$attrs"
    @register="registerModal"
    destroyOnClose
    title="选择需要审核剧集"
    @ok="handleSubmit"
  >
    <BasicTable @register="registerTable" :rowSelection="rowSelection"></BasicTable>
  </BasicModal>
</template>
<script lang="ts" setup>
import { toRaw, ref } from "vue";
import { BasicModal, useModalInner } from "/src/components/Modal";
import { BasicTable } from "/src/components/Table";
import { waitAuditing, replaceAuditing } from "../category.api";
import { waitColumns } from "../category.data";
import { useListPage } from "/@/hooks/system/useListPage";
import { useMessage } from "/@/hooks/web/useMessage";

const { createMessage } = useMessage();
// 获取emit
const emit = defineEmits(["register", "success"]);
const id = ref("");
const dramaId = ref("");

const [registerModal, { setModalProps, closeModal }] = useModalInner(async (data) => {
  id.value = data?.id;
  dramaId.value = data?.dramaId;
});

// 列表页面公共参数、方法
const { tableContext } = useListPage({
  designScope: "drama-series",
  tableProps: {
    columns: waitColumns,
    useSearchForm: false,
    showTableSetting: false,
    showActionColumn: false,
    api: waitAuditing,
    beforeFetch: (v) => {
      v["id"] = id.value;
    },
    actionColumn: {
      width: 250,
    },
  },
});

//注册table数据
const [registerTable, {}, { rowSelection, selectedRows }] = tableContext;

/**
 * 检查名称是否重复，要求勾选的内容不能有重复的
 */
function checkRepeat(data: Array) {
  let tmp = data.sort();
  for (var i = 0; i < tmp.length - 1; i++) {
    if (tmp[i] == tmp[i + 1]) {
      createMessage.error(`${tmp[i]}选择重复，每一集仅能选择一个进行替换审核`);
      return true;
    }
  }
  return false;
}

//表单提交事件
async function handleSubmit() {
  try {
    const selectRows = toRaw(selectedRows.value);
    if (!selectedRows && selectedRows.length <= 0) {
      createMessage.error("需要指定替换剧集");
      return;
    }
    setModalProps({ confirmLoading: true });
    const tmpData = selectRows.map((item) => item.name);
    if (checkRepeat(tmpData)) {
      return;
    }
    const replaceSeries = selectRows.map((item) => {
      return { name: item.name, mediaId: item.mediaId };
    });
    const reqData = {
      foreignKey: id.value,
      dramaId: dramaId.value,
      series: replaceSeries,
    };
    await replaceAuditing(reqData);
    closeModal();
    emit("success");
  } finally {
    setModalProps({ confirmLoading: false });
  }
}
</script>
