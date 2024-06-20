<template>
	<view class="acc">
		<view class="acc_top">
			<view class="top_core">
				<view class="top_rech">
					<view class="top_number">
						999
					</view>
					<view class="top_text">
						充值熊币
					</view>
				</view>
				<view class="divider">

				</view>
				<view class="top_rech">
					<view class="top_number">
						999
					</view>
					<view class="top_text">
						赠送熊币
					</view>
				</view>
			</view>
			<button class="top_btn">充值</button>
			<view class="top_title">
				赠送的能币有限期为5天，使用时有限扣除赠送熊币
			</view>
		</view>

		<view class="acc_bot">
			<view class="bot_sub">
				<zy-segmented :values="items" :current="current" @onClickItem="onClickItem"
					activeColor="#e30806"></zy-segmented>
			</view>
			<view class="bot_list">
				<u-list @scrolltolower="scrolltolower" height="100%">
					<u-list-item>
						<u-cell :border="false">
							<view class="list_left" slot="title">
								<view class="left">
									<view class="left_rech">
										充值
									</view>
									<view class="left_time">
										2024年4月22日 23:22
									</view>
								</view>
							</view>
							<view slot="value" class="list_right">
								<view class="right">
									<view class="right_gold">
										+300熊币
									</view>
									<view class="right_order">
										90898789777788CZ
									</view>
								</view>
							</view>
						</u-cell>
					</u-list-item>
				</u-list>
			</view>
		</view>
	</view>
</template>

<script>
	import zySegmented from "./components/zy-segmented-control/zy-segmented-control.vue"
	export default {
		components: {
			zySegmented
		},
		data() {
			return {
				items: ['充值记录', '消费记录'], //分段器名称
				current: 1, //分段器默认初始值
			};
		},

		methods: {
			onClickItem(e) {
				this.current = e
			},


		}

	}
</script>

<style lang="scss">
	page {
		background-color: #f2f5f7;
	}

	.acc {
		padding-top: 30rpx;
		width: 100%;

		&_top {
			width: 90%;
			height: 400rpx;
			margin: auto;
			background-color: white;

			.top_core {
				height: 200rpx;
				display: flex;
				justify-content: space-around;
				align-items: center;
			}

			.divider {
				width: 1px;
				height: 100rpx;
				background-color: #ccc;
			}

			.top_rech {
				height: 100rpx;
				display: flex;
				flex-direction: column;
				align-items: center;
				justify-content: space-around;

			}

			.top_number {
				font-size: 40rpx;
				font-weight: bold;
			}

			.top_text {
				font-size: 26rpx;
			}

			.top_btn {
				width: 90%;
				margin: auto;
				background-color: #ff0066;
				color: white;
				font-weight: bold;
				height: 70rpx;
				line-height: 70rpx;
			}

			.top_title {
				padding-top: 20rpx;
				width: 90%;
				margin: auto;
				font-size: 26rpx;
			}
		}

		&_bot {
			width: 90%;
			margin: auto;
			height: 600rpx;
			background-color: white;
			margin-top: 30rpx;

			.bot_sub {
				width: 60%;
				margin: auto;
			}

			.left {
				display: flex;
				flex-direction: column;
				align-items: flex-start;

				&_rech {
					font-weight: bold;
				}

				&_time {
					padding-top: 20rpx;
					font-size: 22rpx;
				}

			}

			.right {
				display: flex;
				flex-direction: column;
				align-items: flex-end;

				&_gold {
					color: #e30806;
					font-weight: bold;
				}

				&_order {
					padding-top: 20rpx;
					font-size: 22rpx;
				}
			}
		}
	}
</style>