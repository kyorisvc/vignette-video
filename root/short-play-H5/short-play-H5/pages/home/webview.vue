<!-- pages/common/webview.vue -->
<template>
  <view class="webview-container">
    <web-view :src="url"></web-view>
  </view>
</template>

<script>
export default {
  data() {
    return {
      url: ''
    };
  },
  onLoad(options) {
    if (options.url) {
      this.url = decodeURIComponent(options.url);
    }
    
    // 如果需要自定义标题
    if (options.title) {
      uni.setNavigationBarTitle({
        title: options.title
      });
    }
  }
}
</script>