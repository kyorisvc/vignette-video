<template>
	<view class="page_content">
		<!-- <view class="head_content">
			<CustomNavbar :left="0" title="我的"></CustomNavbar>
			
		</view> -->
		<view class="infoBox">
			<view class="navbar">个人中心</view>
			<view class="userinfo_box" v-if="userInfoStore" @click="jumpView('/pages/user/info/index')">
				<view class="avatar">
					<image class="image" :src="userInfoStore.avatar" mode="aspectFill"></image>
				</view>
				<view class="info">
					<view class="nickname">
						<text class="text">{{ userInfoStore.nickname }}</text>
						<image class="image" v-if="userInfoStore.is_vip == 1" src="/static/icons/vip.png"
							mode="widthFix" @click="openVip"></image>
					</view>
					<view class="msg" v-if="iosIsPay">
						<text class="text">ID：{{ userInfoStore.user_id }}</text>
						<text class="copy" @click.stop="copyText(userInfoStore.user_id)">复制</text>
					</view>
					<view class="msg" v-else>
						<text class="text">ID：{{ userInfoStore.user_id }} | VIP会员2023-22-22到期</text>
						<text class="copy" @click.stop="copyText(userInfoStore.user_id)">复制</text>
					</view>
				</view>
				<image class="arrow" src="/static/icons/arrow.png" mode="widthFix"></image>
			</view>
			<view class="userinfo_box" v-else @click="jumpView('/pages/login/login')">
				<view class="avatar">
					<image class="image" src="/static/images/avatar.png" mode="aspectFill"></image>
				</view>
				<view class="info">
					<view class="nickname">
						<text class="text">未登录</text>
					</view>
					<view class="msg"></view>
				</view>
			</view>
		</view>
		<view class="main_content">
			<view class="vip_card">
				<view class="vip_box">
					<view class="left" @click="openVip">
						<view class="line1">VIP会员
							<view class="kaitong" v-if="iosIsPay">未开通</view>
							<view class="kaitong" v-else>已开通</view>
						</view>

						<view class="line2">每天不到1毛钱开通会员<u-icon name="arrow-right" color="#000" size="14"></u-icon>
						</view>
					</view>
				</view>
			</view>
			<view class="integral_box" @click="jumpView('/pages/user/integral/index')">
				<view class="right">
					<text class="text">帐户余额:</text>
					<image class="image" src="/static/icons/integral.png" mode="widthFix"></image>
					<text class="text">{{ userInfoStore.usable || 0 }}</text>
				</view>
				<view class="left">充值</view>
			</view>
			<view class="moinublock">
				<view class="oinuntlist">
					历史记录
					<image src="../../static/hunjiaotoa.png" mode=""></image>
				</view>
				<view class="der-title-Images">
					<view class="der-title-Images-swrist">
						<view class="liwecint" v-for="(lItem, lIndex) in mounList" :key="lItem.id">
							<view class="item item1" @click="openVideoDetail(lItem)">
								<view class="img">
									<image class="image" :src="lItem.image" mode="aspectFill"></image>
									<view class="count">
										<u-icon name="play-right-fill" color="#fff" size="14"></u-icon>{{lItem.number}}万
									</view>
								</view>
								<view class="info">
									<view class="title u-line-1">{{ lItem.name }}</view>
									<!-- <view class="text u-line-1">{{lItem.description}} · {{ lItem.es}}</view> -->
								</view>
							</view>
						</view>
					</view>
				</view>
			</view>
			<view class="card_box">
				<view class="oinuntlist">
					功能列表
					<!-- <image src="../../static/hunjiaotoa.png" mode=""></image> -->
				</view>
				<view class="dalisewier">
					<view class="item" @click="jumpView('/pages/video/record')" v-for="(item,index) in videoList">
						<!-- <view class="icon">
							<image class="image" :src="item.img" mode="aspectFill"></image>
						</view> -->
						<!-- <view class="text">{{ item.text }}</view> -->
						<view class="vlist" :key="item.id">
							<image class="video-pic" :src="item.img" mode="widthFix"></image>
							<view style="color: #000;" class="text">{{ item.text }}</view>
						</view>
					</view>
				</view>

			</view>

			<view class="menu_box">
				<view class="item" v-for="(item, index) in menuList" :key="item.id"
					@click="menuItemClick(item.rid, item.text, item.path)">
					<view class="left">
						<view class="icon">
							<image class="image" :src="item.img" :style="{ width: item.width }" mode="widthFix"></image>
						</view>
						<view class="text">{{ item.text }}</view>
					</view>
					<view class="right">
						<u-icon name="arrow-right" color="#fff" size="12" :bold="true"></u-icon>
						<!-- <image class="image" src="/static/icons/arrow.png" mode="widthFix"></image> -->
					</view>
				</view>
			</view>
			<view class="copyright" v-if="copyrightData.length" @click="debugClick">
				<view class="item" v-for="(item, index) in copyrightData" :key="index">
					<image class="image" v-if="item.image" :src="item.image" mode="widthFix"></image>
					<!-- #ifdef MP-WEIXIN -->
					<text class="text">{{ item.name }}</text>
					<!-- #endif -->
					<!-- #ifdef H5 -->
					<a v-if="item.url" :href="item.url" target="_blank" rel="">
						<text class="text">{{ item.name }}</text>
					</a>
					<text v-else class="text">{{ item.name }}</text>
					<!-- #endif -->
				</view>
			</view>
			<view class="alert_box"
				v-if="platform != 'H5' && token && userInfoStore && configStore.system.mobile_switch == 1">
				<view class="item" v-if="!userInfoStore.verification.mobile">
					<text class="text">您还没有绑定手机号</text>
					<text class="btn" @click="alertBindButton('mobile')">去绑定</text>
				</view>
			</view>
			<u-modal :show="cdkey.show" :title="cdkey.title" :showCancelButton="true" @confirm="cdkeyConfirm"
				@cancel="cdkey.show = false">
				<view style="width: 100%;">
					<u-input v-model="cdkey.value" :customStyle="inputStyle" clearable placeholder="请输入兑换码"
						@change="inputChange" @blur="inputChange"></u-input>
				</view>
			</u-modal>
		</view>
	</view>
</template>

<script>
	import {
		mapState,
		mapGetters,
		mapMutations,
		mapActions
	} from "vuex"
	export default {
		data() {
			return {
				buttonStyle: {
					width: '100%',
					height: '100%',
					border: 'none',
					fontSize: '24rpx',
					color: '#DF9B45',
					background: '#fff',
					borderRadius: '8rpx',
					fontWeight: 'bold'
				},
				cardList: [{
						id: 1,
						img: '/static/icons/menu_2.png',
						text: '观看记录',
						path: '/pages/video/record'
					},
					{
						id: 2,
						img: '/static/icons/menu_3.png',
						text: '申请分销商',
						path: '/pages/user/dealer/index'
					},
					{
						id: 3,
						img: '/static/icons/menu_4.png',
						text: '分享赚钱',
						path: '/pages/user/share/index'
					},
					{
						id: 4,
						img: '/static/icons/menu_1.png',
						text: '卡密兑换',
						path: ''
					},
				],
				menuList: [
					// #ifndef APP-PLUS
					{
						id: 1,
						img: '/static/icons/list_2.png',
						width: '32rpx',
						text: '邀请好友',
						rid: '',
						path: '/pages/user/share/poster'
					},
					// #endif
					{
						id: 7,
						img: '/static/icons/list_2.png',
						width: '28rpx',
						text: '获取积分',
						rid: '',
						path: '/pages/user/integral/task'
					},
					{
						id: 2,
						img: '/static/icons/list_4.png',
						width: '28rpx',
						text: '用户协议',
						rid: ''
					},
					{
						id: 3,
						img: '/static/icons/list_2.png',
						width: '28rpx',
						text: '隐私协议',
						rid: ''
					},
					{
						id: 4,
						img: '/static/icons/list_3.png',
						width: '28rpx',
						text: '法律声明',
						rid: ''
					},
					{
						id: 5,
						img: '/static/icons/list_5.png',
						width: '32rpx',
						text: '联系我们',
						rid: ''
					},
					{
						id: 6,
						img: '/static/icons/list_3.png',
						width: '28rpx',
						text: '关于我们',
						rid: ''
					},
				],
				copyrightData: this.$store.state.app.copyright || [], // 版权说明
				platform: this.$utils.platforms(),
				configStore: this.$store.state.app.config,
				userInfoStore: this.$store.state.user.userInfo,
				debug: {
					count: 0,
					timer: null
				},
				cdkey: {
					show: false,
					title: '卡密兑换',
					value: '',
				},
				inputStyle: {},
				videoList: [{
						id: 4,
						img: '../../static/icons/wx.png',
						width: '28rpx',
						text: '账户详情',
						rid: ''
					},
					{
						id: 5,
						img: '../../static/icons/wx.png',
						width: '32rpx',
						text: '关于我们',
						rid: ''
					},
					{
						id: 6,
						img: '../../static/icons/wx.png',
						width: '28rpx',
						text: '联系我们',
						rid: ''
					},
					{
						id: 7,
						img: '../../static/icons/wx.png',
						width: '28rpx',
						text: '系统设置',
						rid: ''
					},
					{
						id: 8,
						img: '../../static/icons/wx.png',
						width: '28rpx',
						text: '异常反馈',
						rid: ''
					},
				],
				mounList: [{
						id: 1,
						image: '../../static/01.jpg',
						name: '测试测试测试',
						es: '100集',
						description: '穿越',
						number: '1000'
					},
					{
						id: 2,
						image: '../../static/01.jpg',
						name: '测试测试测试',
						es: '100集',
						description: '穿越',
						number: '1000'
					},
					{
						id: 3,
						image: '../../static/01.jpg',
						name: '测试测试测试',
						es: '100集',
						description: '穿越',
						number: '1000'
					},
					{
						id: 4,
						image: '../../static/01.jpg',
						name: '测试测试测试',
						es: '100集',
						description: '穿越',
						number: '1000'
					},
				]
			}
		},
		computed: {
			...mapGetters("user", ["token", "userInfo"]),
			...mapGetters("app", ["config", "copyright", "richtext", "iosIsPay"]),
		},
		watch: {
			config: {
				deep: true,
				handler: function(newValue, oldValue) {
					this.configStore = newValue
				}
			},
			userInfo: {
				deep: true,
				handler: function(newValue, oldValue) {
					this.userInfoStore = newValue
				}
			},
			copyright(newValue, oldValue) {
				this.copyrightData = newValue
			},
			richtext(newValue, oldValue) {
				newValue && this.initMenuList(newValue)
			}
		},
		onPullDownRefresh() {
			// if(this.token) {
			// 	this.getUserInfo().then(res => {
			// 		uni.stopPullDownRefresh()
			// 	}).catch(err => {
			// 		uni.stopPullDownRefresh()
			// 	})
			// } else {
			// 	uni.stopPullDownRefresh()
			// }
		},
		onLoad() {
			uni.$on('updateUserInfo', () => {
				// this.getUserInfo()
			})

			this.richtext && this.initMenuList(this.richtext)
		},
		onShow() {
			// this.token && this.getUserInfo()
		},
		onUnload() {
			uni.$off('updateUserInfo')
		},
		methods: {
			...mapActions('user', ['getUserInfo']),
			// 调试
			debugClick() {
				// #ifdef MP-WEIXIN
				const env = wx.getAccountInfoSync().miniProgram.envVersion
				if (env != "release") {
					clearTimeout(this.debug.timer);
					this.debug.count++;
					this.debug.timer = setTimeout(() => {
						if (this.debug.count >= 5) {
							uni.showModal({
								title: '配置信息',
								content: `
									(env => ${env}) -
									(domain => ${this.$BASE_URL}) -
									(sign => ${this.$SIGN})
								`
							})
						}
						this.debug.count = 0;
					}, 500);
				}
				// #endif
			},
			alertBindButton(type) {
				if (type == 'wxmp') {
					console.log("绑定微信小程序");
				} else if (type == 'wxoa') {
					console.log("绑定微信公众号");
				} else if (type == 'mobile') {
					console.log("绑定手机号");
					this.jumpView('/pages/user/info/index')
				}
			},
			// 复制
			copyText(info) {
				uni.setClipboardData({
					data: String(info),
					success: () => {
						this.$u.toast('复制成功')
					}
				});
			},
			// 富文本ID
			initMenuList(data) {
				this.menuList.map(item => {
					switch (item.id) {
						case 2:
							item.rid = data.user_protocol
							break;
						case 3:
							item.rid = data.privacy_protocol
							break;
						case 4:
							item.rid = data.legal_notice
							break;
						case 5:
							item.rid = data.contact_us
							break;
						case 6:
							item.rid = data.about_us
							break;
					}
				})
			},
			// 菜单列表点击
			menuItemClick(id, title, url) {
				if (url) {
					if (!this.token) return this.$u.toast('请先登录!')
					this.jumpView(url)
				} else {
					if (!id) return this.$u.toast('功能正在开发中')
					const obj = {
						id,
						title
					}
					this.jumpView(`/pages/user/info/richtext?d=${encodeURIComponent(JSON.stringify(obj))}`)
				}
			},
			// 会员中心
			openVip() {
				// #ifdef MP-WEIXIN
				if (!this.iosIsPay) return this.jumpView('/pages/user/info/contact')
				// #endif

				if (!this.token) return this.$u.toast('请先登录!')
				this.jumpView('/pages/user/member/index')
			},
			// 输入框验证
			inputChange() {
				let result = false
				if (!this.cdkey.value) {
					this.inputStyle = {
						borderColor: 'red !important'
					}
				} else {
					this.inputStyle = {}
					result = true
				}
				return result
			},
			// 卡密兑换
			cdkeyConfirm() {
				if (!this.inputChange()) return
				uni.showLoading({
					title: '兑换中'
				})

				this.$request('user.cdkey', {
					crypto: this.cdkey.value,
					platform: this.$utils.platforms()
				}).then(res => {
					if (res.code === 1) {
						this.getUserInfo()
						this.$u.toast(res.msg)
					}
					this.cdkey.value = ''
					this.cdkey.show = false
					// uni.hideLoading()
				}).catch(err => {
					this.$u.toast('兑换失败')
					this.cdkey.value = ''
					this.cdkey.show = false
					uni.hideLoading()
				})
			},
			// 功能区点击
			cardItemClick(item) {
				if (!item.path) {
					if (item.id === 4) {
						if (!this.token) return this.$u.toast('请先登录!')
						this.cdkey.show = true
					} else {
						this.$u.toast('暂未开放')
					}
				} else {
					if (item.id === 2) {
						// #ifdef MP-WEIXIN
						if (!this.iosIsPay) return this.jumpView('/pages/user/info/contact')
						// #endif
					}
					if (!this.token) return this.$u.toast('请先登录!')
					this.jumpView(item.path)
				}
			},
		}
	}
</script>

<style lang="scss" scoped>
	.page_content {
		position: relative;

		// .head_content {
		// 	padding: 88rpx 40rpx 0 40rpx;

		// }
		.infoBox {
			padding: 88rpx 40rpx 40rpx 40rpx;
			background-color: red;

			.navbar {
				font-size: 48rpx;
				font-weight: bold;
				margin-bottom: 16rpx;
				color: #fff;
			}

			.userinfo_box {

				display: flex;
				align-items: center;
				position: relative;

				.arrow {
					position: absolute;
					top: 50%;
					right: 0;
					transform: translateY(-50%) rotate(0deg);
					width: 44rpx;
				}

				.avatar {
					width: 104rpx;
					height: 104rpx;
					border-radius: 50%;
					border: 2rpx solid #fff;
					overflow: hidden;

					.image {
						width: 100%;
						height: 100%;
						border-radius: 50%;
					}
				}

				.info {
					flex: 1;
					margin-left: 32rpx;

					.nickname {
						display: flex;

						.text {
							font-size: 34rpx;
							color: #fff;
							font-weight: 900;
						}

						.image {
							width: 52rpx;
							margin-left: 8rpx;
						}
					}

					.msg {
						margin-top: 20rpx;
						font-size: 24rpx;

						.text {
							color: #fff;
						}

						.copy {
							color: #5E5E5E;
							margin-left: 8rpx;
							text-decoration: underline;
							display: inline-block;
						}
					}
				}
			}
		}

		.main_content {
			padding: 0 40rpx 152rpx 40rpx;
			overflow-y: auto;
			background-color: #f2f5f7;
			

			.vip_card {
				border-radius: 8rpx;
				overflow: hidden;
				margin: 16rpx 0;

				.vip_box {
					width: 100%;
					padding: 32rpx;
					box-sizing: border-box;
					background: #DF9B45;
					background-image: url('~@/static/images/vip_bg.png');
					background-size: 100% 100%;
					background-repeat: no-repeat;
					display: flex;
					align-items: center;
					justify-content: space-between;

					.left {
						color: #fff;
						display: flex;
						justify-content: space-between;
						align-items: center;
						width: 100%;

						.line1 {
							font-size: 32rpx;
							font-weight: bold;
							display: flex;
							align-items: center;
						}

						.kaitong {
							font-size: 20rpx;
							margin-left: 32rpx;
							padding: 8rpx 16rpx;
							font-weight: 300;
							background-color: #F2F5F7;
							color: #333333;
							border-radius: 8rpx;
						}


						.line2 {
							font-size: 28rpx;
							display: flex;
							align-items: center;
							color: #4D4D4D;
							/deep/.u-icon {
								margin-top: 6rpx;
							}
						}
					}

					.right {
						// width: 156rpx;
						// height: 60rpx;
					}
				}


			}

			.integral_box {
				margin-bottom: 16rpx;
				height: 92rpx;
				background: #fff;
				display: flex;
				align-items: center;
				justify-content: space-between;
				color: #4D4D4D;
				padding: 0 20rpx;
				font-size: 28rpx;
				font-weight: 600;
				border-radius: 8rpx;

				.left {
					color: #fff;
					border-radius: 50rpx;
					width: 100rpx;
					height: 50rpx;
					background-color: #FF0066;
					line-height: 50rpx;
					text-align: center;
				}

				.right {
					display: flex;
					align-items: center;

					.image {
						width: 30rpx;
						margin-right: 8rpx;
						margin-left: 12rpx;
					}

					.text {}
				}
			}

			.oinuntlist {
				font-size: 28rpx;
				font-weight: 800;
				color: #4D4D4D;
				position: relative;

				image {
					width: 26rpx;
					height: 26rpx;
					position: absolute;
					top: 50%;
					right: 0;
					transform: translateY(-50%);
				}
			}

			.moinublock {
				// display: flex;
				// flex-wrap: wrap;

				border-radius: 8rpx;
				padding: 20rpx;
				background: #fff;
				margin-bottom: 20rpx;

				.der-title-Images {
					width: 100%;
					// padding: 0 24rpx;
					overflow: hidden;
					margin-top: 24rpx;

					.der-title-Images-swrist {
						width: 100%;
						overflow: auto;
						white-space: nowrap;

						// padding: 0 24rpx;
						.liwecint {
							// width: 200rpx;
							// height: 200rpx;
							// background: #1F1F1F;
							border-radius: 12rpx 12rpx 12rpx 12rpx;
							// width: 100%;
							margin-right: 20rpx;
							display: inline-block;
						}

						.item {
							width: 100%;

							&.item1 {

								&:nth-child(10n),
								&:nth-child(10n-3),
								&:nth-child(10n-6) {
									margin-right: 0;
								}
							}

							&.item2 {
								&:nth-child(3n) {
									margin-right: 0;
								}
							}

							.img {
								width: 164rpx;
								height: 218rpx;
								border-radius: 16rpx;
								overflow: hidden;
								position: relative;

								.image {
									width: 100%;
									height: 100%;
								}

								.count {
									position: absolute;
									left: 24rpx;
									bottom: 24rpx;
									color: #fff;
									display: flex;
									align-items: center;
									font-size: 28rpx;
								}
							}

							.info {
								margin-top: 16rpx;

								.title {
									font-size: 28rpx;
									color: #111;
									// font-weight: 700;
								}

								.text {
									font-size: 24rpx;
									color: #666;
									margin-top: 4rpx;
								}
							}
						}
					}

					.der-title-Images-swrist::-webkit-scrollbar {

						display: none;

					}
				}
			}

			.card_box {

				border-radius: 16rpx;
				padding-top: 20rpx;
				background: #fff;
				padding-left: 30rpx;

				.dalisewier {
					display: flex;
					padding-top: 20rpx;
					flex-wrap: wrap;
				}

				.vlist {
					// margin-right: 64rpx;
				}

				.video-pic {
					width: 60rpx;
					height: 60rpx;
					display: block;
					margin: auto;
				}

				.item {
					margin-right: 72rpx;
					margin-bottom: 20rpx;

					.icon {
						width: 84rpx;
						height: 84rpx;
						margin: 0 auto;

						.image {
							width: 100%;
							height: 100%;
						}
					}

					.text {
						font-size: 24rpx;
						color: #999;
						color: #fff;
						text-align: center;
						margin-top: 8rpx;
					}
				}

				.item:nth-child(4n) {
					margin-right: 0rpx;
				}
			}

			.menu_box {
				display: none;
				background: #fff;
				border-radius: 8rpx;
				padding: 30rpx 40rpx;
				margin-top: 40rpx;
				background: linear-gradient(141.96deg, #EE7F33 0%, #FFB98A 100%);

				.item {
					display: flex;
					align-items: center;
					justify-content: space-between;
					padding: 28rpx 0;

					.left {
						display: flex;
						align-items: center;

						.icon {
							width: 36rpx;
							height: 36rpx;
							display: flex;
							align-items: center;
							justify-content: center;

							.image {
								width: 100%;
							}
						}

						.text {
							font-size: 28rpx;
							// color: #333;
							color: #fff;
							margin-left: 40rpx;
							font-weight: bold;
						}
					}

					.right {
						.image {
							width: 32rpx;
						}
					}
				}
			}

			.copyright {
				margin-top: 60rpx;

				.item {
					display: flex;
					align-items: center;
					justify-content: center;
					line-height: 36rpx;

					a {
						text-decoration: none;
					}

					.image {
						width: 30rpx;
						margin-right: 8rpx;
					}

					.text {
						font-size: 24rpx;
						color: rgba(#999, 0.5);
					}
				}
			}

			.alert_box {
				width: 100%;
				padding: 0 40rpx;
				position: absolute;
				bottom: 20rpx;
				left: 0;

				.item {
					padding: 20rpx;
					border-radius: 20rpx;
					background: rgba(0, 0, 0, 0.9);
					color: #fff;
					font-size: 28rpx;
					display: flex;
					align-items: center;
					justify-content: space-between;

					.text {}

					.btn {
						background: #C78021;
						padding: 8rpx 20rpx;
						border-radius: 10rpx;
					}
				}
			}
		}
	}
</style>
