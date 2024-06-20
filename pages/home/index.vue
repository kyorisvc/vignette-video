
<template>
	<view class="page_content">
		<view class="head_content">
			<view class="navbar">推荐</view>
		</view>
		<view class="main_content">
			<view class="content_box">
				<view class="tabs">
					<view class="itemList">
						<view class="items" :class="{ active: tabsActive.id == tabItem.id }" v-for="(tabItem, tabIndex) in tabsList" :key="tabIndex" @click="changeTabs(tabItem)">{{ tabItem.name }}</view>
					</view>
					<view class="icon" @click="opShow">
						<u-icon name="arrow-down" color="#000" size="14"></u-icon>
					</view>
					<view class="backls" v-if="show">
						
					</view>
					<view class="opBox" v-if="show">
						<view class="opTitle">
							<view class="text">筛选</view>
							<view class="close" @click="close"><u-icon name="close" color="#000" size="18"></u-icon></view>
						</view>
						<view class="opContent">
							<view class="boxT">
								<view class="t-title">频道</view>
								<view class="t-content">
									<view class="t-item" :class="{ active: tabItem.type}" v-for="(tabItem, tabIndex) in channel" :key="tabIndex" @click="choiceTabs(tabIndex)">{{ tabItem.name }}</view>
								</view>
							</view>
							<view class="boxC">
								<view class="c-title">集数</view>
								<view class="c-content">
									<view class="c-item" :class="{ active: tabItem.type}" v-for="(tabItem, tabIndex) in episodes" :key="tabIndex" @click="episodesTabs(tabIndex)">{{ tabItem.name }}</view>
								</view>
							</view>
							<view class="boxB">
								<view class="b-title">分类</view>
								<view class="b-content">
									<view class="b-item" :class="{ active: tabItem.type}" v-for="(tabItem, tabIndex) in classification" :key="tabIndex" @click="classTabs(tabIndex)">{{ tabItem.name }}</view>
								</view>
							</view>
							<view class="btnBox">
								<view class="reset" @click="reset">重置</view>
								<view class="confirm" @click="confirm">确认</view>
							</view>
						</view>
					</view>
				</view>
				<view class="list" v-if="videoList.length > 0">
					<block v-for="(lItem, lIndex) in videoList" :key="lItem.id">
						<view class="item item1" @click="openVideoDetail(lItem)">
							<view class="img">
								<image class="image" :src="lItem.image" mode="aspectFill"></image>
								<view class="count">
									<u-icon name="play-right-fill" color="#fff" size="14"></u-icon>{{lItem.number}}万
								</view>
							</view>
							<view class="info">
								<view class="title u-line-1">{{ lItem.name }}</view>
								<view class="text u-line-1">{{lItem.description}} · {{ lItem.es}}</view>
							</view>
						</view>
					</block>
				</view>
				<view class="nodata" v-else>
					<u-empty mode="data" icon="http://cdn.uviewui.com/uview/empty/data.png" />
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	import { mapState, mapGetters, mapMutations, mapActions } from "vuex"
	export default {
		data() {
			return {
				show:false,
				navbarTitle: this.$store.state.app.title || '推荐',
				tabsActiveStyle: {
					color: '#EE7F33',
					fontSize: '32rpx',
					fontWeight: 'bold',
				},
				tabsInactiveStyle: {
					color: '#666666'
				},
				contentCurrent: 0,
				refreshStatus: true,
				isRefresh: false,
				tabsList: [
					{ id: 1, name: '推荐', type: 'recommend' },
					{ id: 2, name: '最新', type: 'new' },
					{ id: 3, name: '热门', type: 'hot' },
					{ id: 4, name: '好评', type: 'score' },
					{ id: 5, name: '免费', type: 'free' },
					{ id: 6, name: '推荐', type: 'recommend' },
					{ id: 7, name: '最新', type: 'new' },
					{ id: 8, name: '热门', type: 'hot' },
					{ id: 9, name: '好评', type: 'score' },
					{ id: 10, name: '免费', type: 'free' },
				],
				channel:[
					{ id: 1, name: '推荐', type: false},
					{ id: 2, name: '最新', type: false },
				],
				episodes:[
					{ id: 1, name: '1-30级', type: false },
					{ id: 2, name: '30集以上', type: false },
					{ id: 3, name: '60集以上', type: false},
				],
				classification:[
					{ id: 1, name: '推荐', type: false},
					{ id: 2, name: '最新', type: false},
				],
				tabsActive: {},
				isTabsFixed: false,
				videoList:[
					{id:1,image:'../../static/01.jpg',name:'测试测试测试',es:'100集',description:'穿越',number:'1000'},
					{id:2,image:'../../static/01.jpg',name:'测试测试测试',es:'100集',description:'穿越',number:'1000'},
					{id:3,image:'../../static/01.jpg',name:'测试测试测试',es:'100集',description:'穿越',number:'1000'},
					{id:4,image:'../../static/01.jpg',name:'测试测试测试',es:'100集',description:'穿越',number:'1000'},
					{id:5,image:'../../static/01.jpg',name:'测试测试测试',es:'100集',description:'穿越',number:'1000'},
					{id:6,image:'../../static/01.jpg',name:'测试测试测试',es:'100集',description:'穿越',number:'1000'},
					{id:7,image:'../../static/01.jpg',name:'测试测试测试',es:'100集',description:'穿越',number:'1000'},
					{id:8,image:'../../static/01.jpg',name:'测试测试测试',es:'100集',description:'穿越',number:'1000'},
					{id:9,image:'../../static/01.jpg',name:'测试测试测试',es:'100集',description:'穿越',number:'1000'},
					{id:10,image:'../../static/01.jpg',name:'测试测试测试',es:'100集',description:'穿越',number:'1000'},
					{id:11,image:'../../static/01.jpg',name:'测试测试测试',es:'100集',description:'穿越',number:'1000'},
					{id:12,image:'../../static/01.jpg',name:'测试测试测试',es:'100集',description:'穿越',number:'1000'},
					{id:13,image:'../../static/01.jpg',name:'测试测试测试',es:'100集',description:'穿越',number:'1000'},
					{id:14,image:'../../static/01.jpg',name:'测试测试测试',es:'100集',description:'穿越',number:'1000'},
				]
			}
		},
		computed: {
			...mapGetters("user", ["token", "userInfo"]),
			...mapGetters("app", ["title"]),
		},
		watch: {
			title(newValue, oldValue) {
				this.navbarTitle = newValue
			}
		},
		onLoad() {
			// this.getVideoClassify()
		},
		methods: {
			opShow(){
				this.show = true
			},
			close(){
				this.show = false
			},
			// 	收藏
			handleCollect(id, collect, index) {
				if(collect == 0) {
					const obj = { vid: id, type: 'favorite' }
					this.$request('video.addRecord', obj, false).then(res => {
						if(res.code === 1) {
						}
					})
				} else {
					const obj = { ids: id, type: 'favorite' }
					this.$request('video.deleteRecord', obj, false).then(res => {
						if(res.code === 1) {
						}
					})
				}
			},
			// 获取视频分类
			getVideoClassify() {
				this.$request('video.classify').then(res => {
					if(res.code === 1) {
						
					}
				})
			},
			// 获取视频列表
			getVideoList() {
				const obj = {
					
				}
				this.$request('video.list', obj).then(res => {
					if(res.code === 1) {
						
					}
					this.refreshStatus = false
					this.isRefresh = false
				}).catch(err => {
					this.refreshStatus = false
					this.isRefresh = false
				})
			},
			// 下拉刷新
			refreshHandle() {
				this.refreshStatus = true
				if(!this.isRefresh) {
					this.isRefresh = true
					
					this.getVideoList()
				}
			},
			// 滚动监听
			scrollHandle(e) {
				if(this.contentCurrent == 0) {
					this.isTabsFixed = e.detail.scrollTop > 200 ? true : false
				}
			},
			// 触底滚动
			bottomHandle() {
				// this.contentList[this.contentCurrent].page++
				this.getVideoList()
			},
			// 切换tabs
			changeTabs(item) {
				if(item.id == this.tabsActive.id) return
				this.tabsActive = item
				// this.contentList[0].page = 1
				// this.contentList[0].list = []
				this.getVideoList()
			},
			choiceTabs(item) {
				this.channel[item].type = true
			},
			episodesTabs(item){
				this.episodes[item].type = true
			},
			classTabs(item){
				this.classification[item].type = true
			},
			reset(){
				this.channel.map(item => {
					item.type = false
				})
				this.episodes.map(item => {
					item.type = false
				})
				this.classification.map(item => {
					item.type = false
				})
			},
			confirm(){
				this.show = false
			},
			openVideoDetail(item){}
		}
	}
</script>

<style lang="scss" scoped>
	.backls{
		position: fixed;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background-color: rgba(0, 0, 0, .4);
	}
	.page_content {
		overflow: hidden;
		
		.tabs {
			padding-bottom: 30rpx;
			display: flex;
			align-items: center;
			position: relative;
			
			.itemList{
				display: flex;
				align-items: center;
				width: 92%;
				overflow-y: auto;
				
				.items {
					color: #000;
					padding: 6rpx 26rpx;
					border-radius: 8rpx;
					font-size: 32rpx;
					font-weight: 700;
					background-color: #f3f5f7;
					margin-right: 16rpx;
					white-space: nowrap;
					
					&.active {
						background-color:#ffe9f2;
						color: #ff40ac;
					}
				}
			}
			
			.icon{
				width: 8%;
				display: flex;
				justify-content: flex-end;
				align-items: center;
			}
			
			
			.opBox{
				position: absolute;
				top: 0;
				left: 0;
				width: 100%;
				background-color: #fff;
				padding: 32rpx 32rpx 64rpx 32rpx;
				border-radius: 0 0 8px 8px;
				z-index: 9;
				
				.opTitle{
					position: relative;
					.text{
						text-align: center;
						font-weight: bold;
					}
					.close{
						position:absolute;
						top: 50%;
						transform: translateY(-50%);
						right:0;
					}
				}
				.opContent{
					.boxT{
						margin-bottom: 24rpx;
						.t-title{
							margin-bottom: 16rpx;
							color: #4f4f4f;
							font-weight: bold;
						}
						.t-content{
							display: grid;
							grid-template-columns: 1fr 1fr 1fr;
							    grid-gap: 16px;
							.t-item{
								background-color: #f3f5f7;
								display: flex;
								justify-content: center;
								align-items: center;
								height: 100rpx;
								border-radius: 16rpx;
								font-weight: bold;
							}
							.active{
								background-color:#ffe9f2;
								color: #ff40ac;
							}
						}
					}
					.boxC{
						margin-bottom: 24rpx;
						.c-title{
							margin-bottom: 16rpx;
							color: #4f4f4f;
							font-weight: bold;
						}
						.c-content{
							display: grid;
							grid-template-columns: 1fr 1fr 1fr;
							    grid-gap: 16px;
							.c-item{
								background-color: #f3f5f7;
								display: flex;
								justify-content: center;
								align-items: center;
								height: 100rpx;
								border-radius: 16rpx;
								font-weight: bold;
							}
							.active{
								background-color:#ffe9f2;
								color: #ff40ac;
							}
						}
					}
					.boxB{
						margin-bottom: 64rpx;
						.b-title{
							margin-bottom: 16rpx;
							color: #4f4f4f;
							font-weight: bold;
						}
						.b-content{
							display: grid;
							grid-template-columns: 1fr 1fr 1fr;
							grid-gap: 16px;
							.b-item{
								background-color: #f3f5f7;
								display: flex;
								justify-content: center;
								align-items: center;
								height: 100rpx;
								border-radius: 16rpx;
								font-weight: bold;
							}
							.active{
								background-color:#ffe9f2;
								color: #ff40ac;
							}
						}
					}
					.btnBox{
						display: flex;
						align-items: center;
						justify-content: space-between;
						.reset{
							border-radius: 50rpx;
							border: 2rpx solid #000;
							height: 100rpx;
							width: 280rpx;
							text-align: center;
							line-height: 96rpx;
							font-size: 36rpx;
							font-weight: bold;
						}
						.confirm{
							border-radius: 50rpx;
							background-color: #19b9cc;
							color: #fff;
							height: 100rpx;
							width: 280rpx;
							text-align: center;
							line-height: 100rpx;
							font-size: 36rpx;
							font-weight: bold;
						}
					}
				}
			}
			
			&.top {
				height: 0;
				padding: 0 40rpx;
				overflow: hidden;
				transition: all 0.2s linear;
				
				&.show {
					height: 94rpx;
					padding: 20rpx 40rpx;
				}
			}
			
			
		}
		
		.head_content {
			.navbar{
				margin-top: 88rpx;
				padding: 16rpx 40rpx 16rpx 40rpx;
				font-size: 48rpx;
				font-weight: bold;
			}
			.tabs_box {
				padding: 0 20rpx 10rpx;
				position: relative;
				
				.search {
					position: absolute;
					top: 50%;
					right: 0;
					transform: translate(100%, -55%);
				}
			}
		}
		
		.main_content {
			overflow: hidden;
			
			.content_box {
				padding: 0 40rpx 60rpx 40rpx;
				
				.list {
					display: grid;
					grid-template-columns: 1fr 1fr 1fr;
					grid-gap: 8px;
					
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
							width: 100%;
							height: 282rpx;
							border-radius: 16rpx;
							overflow: hidden;
							position: relative;
							
							.image {
								width: 100%;
								height: 100%;
							}
							
							.count{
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
								font-weight: 700;
							}
							
							.text {
								font-size: 24rpx;
								color: #666;
								margin-top: 4rpx;
							}
						}
					}
				}
				
				.nodata {
					padding: 15vh 0;
				}
			}
		}
	}
</style>