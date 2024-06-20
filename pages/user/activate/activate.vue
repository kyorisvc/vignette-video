<template>
	<view class="act">
		<WenTag :list="list" @active="handleToActive" @activepay="handleToactivePay" :width="width"
			:linethrough="linethrough"></WenTag>
		<view class="act_equity">
			<view class="equity_title">
				会员尊享权益
			</view>
			<view class="equity">
				<view class="equity_box" v-for="index in 4" :key="index">
					<view class="equity_left">
						<u-icon name="lock"></u-icon>
					</view>
					<view class="equity_right">
						<view class="right_title">
							短剧随心看
						</view>
						<view class="right_text">
							首月仅39.9元
						</view>
					</view>
				</view>
			</view>
		</view>
		<view class="act_prompt">
			<view class="pro_title">
				温馨提示
			</view>
			<view class="text">
				1.开通VIP会员或自动续费功能前，请您查阅<span class="tt" @click="handleToMember">《会员服务协议》</span @click="handleTo">和<span
					class="tt">《自动续费服务协议》</span>。
			</view>
			<view class="text">
				2.开通自动续费服务后，您可点击“我的-系统设置-自动续费”查看并管理您的自动续费服务。
			</view>
			<view class="text">
				3.如有其他疑问，请<span class="tt" @handleToPhone>联系客服</span>。
			</view>
		</view>
		<view class="act_but">
			<button class="but">立即充值</button>
		</view>
	</view>
</template>

<script>
	import WenTag from '../../../components/tag-select/tag-select.vue'
	export default {
		components: {
			WenTag
		},
		data() {
			return {
				list: [{
					money: '39.9元',
					mon: '原件59元',
					title: '7天VIP会员 到期后39.9元自动续费包周'
				}, {
					money: '49.9元',
					mon: '原件199元',
					title: '31天VIP会员 到期后49.9元自动续费包周'
				}, {
					money: '99.9元',
					mon: '原件599元',
					title: 'VIP会员 所有剧集免费看1年'
				}],
				width: '100%',
				linethrough: 'line-through'
			};
		},
		methods: {
			handleToActive(index, item) {
				this.activeIndex = index;
				// console.log(index);
			},
			handleToactivePay(index, item) {
				// console.log(index);
				// console.log(this.width);
			}
		}
	}
</script>

<style lang="scss" scoped>
	.act {
		width: 90%;
		margin: auto;

		&_equity {
			.equity {
				display: flex;
				flex-wrap: wrap;
				justify-content: space-between;


				&_title {
					margin-top: 25rpx;
					color: #888888;
				}

				&_box {
					margin-top: 25rpx;
					width: 320rpx;
					height: 140rpx;
					display: flex;
					justify-content: center;
					align-items: center;
					background-color: #F2F2F2;

					.right_title {
						font-size: 34rpx;
					}

					.right_text {
						font-size: 26rpx;
						color: #707070;
					}
				}

				.equity_left {
					border-radius: 50%;
					width: 40px;
					height: 40px;
					background-color: red;
					display: flex;
					justify-content: center;
					align-items: center;
					margin-right: 15rpx;
				}
			}
		}

		&_prompt {
			margin-top: 25rpx;

			.pro_title {
				color: #888888;
				margin-bottom: 25rpx;
			}

			.text {
				font-size: 28rpx;
				color: #888888;
			}

			.tt {
				font-weight: bold;
			}
		}

		&_but {
			margin-top: 25rpx;
			padding-bottom: 25rpx;

			.but {
				background-color: #FF0066;
				color: white;
				height: 60rpx;
				display: flex;
				justify-content: center;
				align-items: center;
			}
		}
	}
</style>