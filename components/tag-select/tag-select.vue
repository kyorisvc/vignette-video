<template>
	<view>
		<view class="act_money">
			<view class="money" :style="{width:width}" @click="handleToActive(index,item)" v-for="(item,index) in list"
				:key="index" :class="{ 'active': activeIndex === index }">
				<u-cell :border="false">
					<view slot="title">
						<view class="core">
							<view class="top">
								<view class="left">
									{{item.money}}
								</view>
								<view class="right">
									<u--text :text="item.mon" :size="13" :decoration="linethrough"
										color="#c6c6c6"></u--text>
								</view>
							</view>
							<view class="bottom">
								{{item.title}}
							</view>
						</view>
					</view>
				</u-cell>
			</view>
		</view>
		<view class="act_pay">
			<view class="pay_title">
				选择支付方式
			</view>
			<view class="pay">
				<view class="pay_box" v-for="(item,index) in 1" :key="index" @click="handleToactivePay(index)"
					:class="{ 'activepay': activeIndexPay === index }">
					<view class="pay_icon">
						<u-icon size="28" name="weixin-fill" color="#19b9cc"></u-icon>
					</view>
					<view class="pay_text">
						微信支付
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		props: ['list', 'width', 'linethrough'],
		data() {
			return {
				activeIndex: 0,
				activeIndexPay: 0
			};
		},
		methods: {
			handleToActive(index, item) {
				this.activeIndex = index;
				this.$emit('active', index, item)
			},
			handleToactivePay(index, item) {
				this.activeIndexPay = index;
				// this.$emit('activepay', index, item)
			}
		}
	}
</script>

<style lang="scss" scoped>
	.active {
		border: 1px solid #ff0066 !important;
		background-color: #fff2f7;
	}

	.activepay {
		border: 1px solid #ff0066 !important;
	}

	.act_money {
		display: flex;
		flex-wrap: wrap;
		justify-content: space-between;

		.money {
			border: 1px solid #747474;
			margin-top: 15rpx;
			border-radius: 10rpx;

			.core {
				display: flex;
				flex-direction: column;
				align-items: flex-start;
			}

			.top {
				display: flex;
				align-items: flex-end;

				.left {
					font-weight: bold;
					font-size: 34rpx;
				}

				.right {
					margin-left: 10rpx;
				}
			}

			.bottom {
				margin-top: 10rpx;
				font-size: 22rpx;
				color: #686868;
			}
		}
	}

	.act_pay {
		margin-top: 15rpx;

		.pay_box {
			margin-top: 15rpx;
			width: 50%;
			height: 80rpx;
			border: 1px solid black;
			border-radius: 8rpx;
			display: flex;
			justify-content: center;
			align-items: center;
		}

		.pay_title {
			color: #888888;
		}

		.pay_text {
			font-size: 26rpx;
			color: #686868;
			margin-left: 5rpx;
		}
	}
</style>