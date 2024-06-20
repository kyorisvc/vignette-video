<template>
	<view class="rech">
		<WenTag :list="list" :width="width" @active="handleToActive" @activepay="handleToactivePay"></WenTag>
		<view class="rech_bottom">
			<view class="bot_title">
				温馨提示
			</view>
			<view class="text">
				1.充值熊币仅限本剧场使用且不支持退款！
			</view>
			<view class="text">
				2.元兑换100熊币，开通VIP会员前，请先阅读<span class="tt">《会员服务协议》</span>。
			</view>
			<view class="text">
				3.充值后账户余额长时间无变化，请记录您的用户ID:2152585095，然后致电客服400-115-1741。
			</view>
			<view class="text">
				4.充值获得的熊币为虚拟商品，一般不可退换，除非法律或协议另有规定的除外。
			</view>
			<view class="text">
				5.未满18周岁的未成年人禁止充值。
			</view>
			<view class="text">
				6.击充值即表示您已阅读并同意<span class="tt">《用户协议》</span>和<span class="tt">《隐私策略》</span>
			</view>
		</view>
		<view class="rech_but">
			<button class="but">立即支付{{money?money:''}}</button>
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
					money: '1元',
					mon: '100熊币',
					title: '额外赠送800熊币'
				}, {
					money: '100元',
					mon: '100熊币',
					title: '额外赠送800熊币'
				}, {
					money: '10元',
					mon: '100熊币',
					title: '额外赠送800熊币'
				}, {
					money: '1000元',
					mon: '100熊币',
					title: '额外赠送800熊币'
				}, {
					money: '10000元',
					mon: '100熊币',
					title: '额外赠送800熊币'
				}, {
					money: '100000元',
					mon: '100熊币',
					title: '额外赠送800熊币'
				}],
				width: '320rpx',
				money: ''

			};
		},
		methods: {
			handleToActive(index, item) {
				this.activeIndex = index;
				// console.log(index, item);
				this.money = item.money
			},
			handleToactivePay(index, item) {
				// console.log(index);
				// console.log(this.width);
			}
		}
	}
</script>

<style lang="scss">
	.rech {
		width: 90%;
		margin: auto;

		.rech_bottom {
			margin-top: 25rpx;

			.bot_title {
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

		.rech_but {
			margin-top: 60rpx;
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