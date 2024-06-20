<template>
	<view class="about">
		<view class="ab_top">
			<view class="top_img">
				<u-avatar-group :urls="urls" size="60"></u-avatar-group>
			</view>
			<view class="top_name">
				迅捷剧场
			</view>
			<view class="top_version">
				V1.0.9
			</view>
		</view>
		<view class="ab_bottom">
			<view class="bot">
				<u-cell size="large" title="单元格" isLink :border="false" v-for="(item,index) in 10" :key="index">
				</u-cell>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				urls: ['https://img2.baidu.com/it/u=1123743540,235942086&fm=253&fmt=auto&app=120&f=JPEG?w=501&h=500']
			};
		}
	}
</script>

<style lang="scss" scoped>
	.about {
		width: 90%;
		margin: auto;

		.ab_top {
			padding-top: 80rpx;
			display: flex;
			flex-direction: column;
			justify-content: center;
			align-items: center;

			.top_name {
				margin-top: 20rpx;
				font-weight: bold;
				font-size: 28rpx;
			}

			.top_version {
				margin-top: 20rpx;
				font-size: 26rpx;
			}
		}

		.ab_bottom {
			margin-top: 40rpx;
		}
	}
</style>