<template>
  <BasicModal
    @register="registerModal"
    destroyOnClose
    title="预览视频"
    @cancel="handleCancel"
  >
    <video width="100%" height="100%" controls v-if="videoUrl">
      <source :src="videoUrl" type="video/mp4" />
      Your browser does not support the video tag.
    </video>
  </BasicModal>
</template>

<script lang="ts" name="preview-video-scope" setup>
import { ref } from "vue";
import { BasicModal, useModalInner } from "/src/components/Modal";

const emit = defineEmits(["register", "success"]);
const videoUrl = ref();

//表单赋值
const [registerModal, { setModalProps, closeModal }] = useModalInner(async (data) => {
  console.log("data=", data);
  videoUrl.value = data.videoUrl;
});

function handleCancel() {
  videoUrl.value = undefined;
  closeModal();
  console.log("关闭了");
}
</script>
