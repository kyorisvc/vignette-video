<template>
  <BasicModal
    v-bind="$attrs"
    width="40%"
    @register="registerModal"
    destroyOnClose
    :title="getTitle"
    @ok="handleSubmit"
  >
    <BasicForm @register="registerForm">
      <template #funcationLogo="{ model, field }">
        <JUpload
          :max-count="1"
          v-model:value="model[field]"
          file-type="image"
          :data="{ custom: '1' }"
        ></JUpload>
        <span style="color: #999; font-size: 12px"
          >点击上传图片，支持JPG、PNG、JPEG，bmp，gif最多可支持1张，单个文件大小不超过10MB</span
        >
      </template>
    </BasicForm>
  </BasicModal>
</template>
<script lang="ts" setup>
import { ref, computed, unref } from "vue";
import { BasicModal, useModalInner } from "/src/components/Modal";
import { BasicForm, useForm } from "/src/components/Form";
import { formSchema } from "../category.data";
import { saveOrUpdateDict } from "../category.api";
import JUpload from "/@/components/Form/src/jeecg/components/JUpload/JUpload.vue";

// 获取emit
const emit = defineEmits(["register", "success"]);
const isUpdate = ref(true);
const expandedRowKeys = ref([]);
const treeData = ref([]);
const isSubAdd = ref(false);
//表单配置
const [registerForm, { resetFields, setFieldsValue, validate, updateSchema }] = useForm({
  schemas: formSchema,
  showActionButtonGroup: false,
  labelCol: {
    xs: { span: 24 },
    sm: { span: 4 },
  },
  wrapperCol: {
    xs: { span: 24 },
    sm: { span: 18 },
  },
});
//表单赋值
const [registerModal, { setModalProps, closeModal }] = useModalInner(async (data) => {
  //重置表单
  await resetFields();
  expandedRowKeys.value = [];
  setModalProps({ confirmLoading: false, minHeight: 80 });
  isUpdate.value = !!data?.isUpdate;
  //update-begin---author:wangshuai ---date: 20230829 for：分类字典data.record为空报错------------
  isSubAdd.value = !data?.isUpdate && data.record && data.record.id;
  //update-end---author:wangshuai ---date: 20230829 for：分类字典data.record为空报错------------
  if (data?.record) {
    //表单赋值
    await setFieldsValue({
      ...data.record,
    });
  }
  updateSchema({
    field: "pid",
    componentProps: { treeData },
  });
});
//设置标题
const getTitle = computed(() => (!unref(isUpdate) ? "新增字典" : "编辑字典"));

/**
 * 根据pid获取展开的节点
 * @param pid
 * @param arr
 */
function getExpandKeysByPid(pid, arr) {
  if (pid && arr && arr.length > 0) {
    for (let i = 0; i < arr.length; i++) {
      if (arr[i].key == pid && unref(expandedRowKeys).indexOf(pid) < 0) {
        expandedRowKeys.value.push(arr[i].key);
        getExpandKeysByPid(arr[i]["parentId"], unref(treeData));
      } else {
        getExpandKeysByPid(pid, arr[i].children);
      }
    }
  }
}
//表单提交事件
async function handleSubmit() {
  try {
    let values = await validate();
    setModalProps({ confirmLoading: true });
    //提交表单
    await saveOrUpdateDict(values, isUpdate.value);
    //关闭弹窗
    closeModal();
    //展开的节点信息
    await getExpandKeysByPid(values["pid"], unref(treeData));
    //刷新列表(isUpdate:是否编辑;values:表单信息;expandedArr:展开的节点信息)
    emit("success", {
      isUpdate: unref(isUpdate),
      isSubAdd: unref(isSubAdd),
      values: { ...values },
      expandedArr: unref(expandedRowKeys).reverse(),
    });
  } finally {
    setModalProps({ confirmLoading: false });
  }
}
</script>
