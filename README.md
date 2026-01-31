### 平台信息

| 平台简称                           | 盼盼短剧 |
| ------------------------------------------ | ------------------------------------------------------------ |
| 平台全称 | 柏萱科技短剧SAAS管理平台 |
| 项目类型 | 微短剧 |
| 支持平台 | 微信小程序丨抖音小程序丨快手小程序丨H5 丨安卓APP 丨苹果IOS |
| 开源模式 | uniApp前端个人开源，商用请联系客服 |
| 开发语言 | 管理端Vue3，前端uniapp、后端JAVA、安卓原生开发、苹果原生开发 |
| 活动通知 | 限时活动，超低折扣、欢迎咨询 |
| 软件版权 | 盼盼短剧小程序：2025SR0027477；微影软件(Android版):2025SR0224146 |
| 当前版本 | V4.4 经销商代理管理平台上线|
| 最后更新 | 2026.1.31 |
| 联系我们 | QQ交流群：977704805 |
| 企业微信 | ![](README_files/2.jpg) |
| 项目演示 | ![](README_files/3.jpg)|
| 应用下载 | 可于【**应用宝**】、【**小米应用商店**】、【**联想乐商店**】、【**应用汇**】、【**魅族应用商店**】搜索微影进行下载	|
| 经销管理   | PC管理端账号：panpan000 密码：panpan000@125  |
| 应用管理   | [PC管理端体验地址，账号密码如下↓](http://test.bxduanju.com/dashboard/analysis) |
| 账号密码   | PC管理端账号：panpan000 密码：panpan000@125  |
| 前端体验   | [前端开源版H5体验地址，请使用微信浏览器体验](http://wx.bxduanju.com) |
| 项目路径   | 在root目录下  |
| 后端文件   | /root/bx-short-video-service  |
| 管理端文件 | /root/bx-short-video-web  |
| 前端文件   | /root/short-play-H5  |
| 数据库文件   | /root/bx_video_h5.sql  |
| 部署文档   | [部署文档](https://doc.weixin.qq.com/doc/w3_AV0AuQYQAM4sfcsCfBSQvKX26w0FR?scode=ACgAVwd5AEwC50NEpfAV0AuQYQAM4)  |

#### 1.项目介绍

##### 1.1技术框架介绍

盼盼短剧是一个基于SpringBoot、MyBatisPlus、Vue2、Webpack、DCloud的前后端分离微短剧项目，支持抖音、微信、快手小程序、H5以及安卓APP，涵盖用户端和后台管理端。用户端采用UniApp开发，兼容微信小程序，提供流畅的跨端体验；后台管理端基于Vue3构建，集成完整的权限管理系统，通过Shiro实现安全认证，结合JWT、WebSocket、Redis和Quartz实现高效的用户会话管理、实时通信和任务调度。安卓APP采用Java/Kotlin双语言体系原生开发，深度优化性能与系统交互，后端依托SpringBoot和MyBatisPlus提供高效的数据处理与业务逻辑支持，数据库采用MySQL，整体架构灵活高效，支持高并发与复杂业务场景。

##### 1.2产品项目介绍

1、盼盼短剧是一款基于**Java后端技术栈**（SpringBoot、MyBatisPlus、Shiro、Quartz）与**UniApp跨端框架**及**安卓原生开发**（Java/Kotlin双语言体系）构建的移动互联网应用程序，专注于为用户提供工作闲暇之余的高品质微短剧视频观看服务。其核心功能包括**微短剧视频流推荐**、**剧集播放**（集成高性能播放器）、**媒资管理系统**（支持短剧上传与分类管理）以及**分销管理系统**（支持分销、提现、签到等营销功能），并深度整合了**微信虚拟支付**、**微信支付**、**支付宝支付**等主流支付渠道，构建了从用户进入小程序或APP到观看剧集、充值解锁、消费体验的完整业务流程闭环。2、盼盼短剧提供了核心功能模块的完整实现，适合开发者快速上手与二次开发。如需获取包括**高级推荐算法**、**多端数据同步**、**企业级权限管理**等在内的标准版功能，请联系客服获取定制化服务。目前，微影安卓APP已接入聚合短剧资源，支持用户上传短剧内容，并通过**应用宝**、**小米应用商店**等主流应用市场发布，用户可搜索“微影”下载体验，享受流畅的短剧观看与互动服务。小程序可以使用各APP分别扫码体验；

#### 2.软件演示体验

##### 2.0.1盼盼短剧系统介绍
![](README_files/1.png)
![](README_files/2.png)
![](README_files/3.png)
![](README_files/4.png)
![](README_files/5.png)
![](README_files/20.png)
![](README_files/21.png)
![](README_files/22.png)
![](README_files/23.png)
![](README_files/6.png)
![](README_files/7.png)
![](README_files/8.png)
![](README_files/9.png)
![](README_files/10.png)
![](README_files/11.png)
![](README_files/12.png)
![](README_files/13.png)
![](README_files/14.png)
![](README_files/15.png)
![](README_files/15.png)
![](README_files/16.png)
![](README_files/17.png)
![](README_files/18.png)

##### 2.0.2经销代理管理系统演示
简介：支持多种分销裂变模式，动态逐级设置比例模式，固定设定比例模式，代理拥有独立后台兼容H5、PC管理端、微信小程序、接入了APP分销管理多端查看数据，需要配合安卓APP使用
#### 经销代理PC管理系统演示
![](README_files/4.jpg)
![](README_files/5.jpg)
![](README_files/6.jpg)
![](README_files/7.jpg)
![](README_files/8.jpg)
![](README_files/9.jpg)
#### 经销代理小程序管理系统演示
| 功能介绍                           | 演示图片 |
| ------------------------------------------ | ------------------------------------------------------------ |
| 【体验】：微信扫一扫进入小程序  | ![](README_files/17.jpg)|
| 【登录】：账号密码进行登录，微信搜索玄珩智析体验  | ![](README_files/11.jpg)|
| 【注册】：支持公司、个体、个人注册成为代理  | ![](README_files/12.jpg)|
| 【首页】：查看收益记录、账户余额数据及其他功能  | ![](README_files/13.jpg)|
| 【收益明细】：系统自动根据广告ECPM收益自动给用户、代理、平台自动分成  | ![](README_files/14.jpg)|
| 【每日记录】：统计每日广告收益  | ![](README_files/15.jpg)|
| 【代理管理】：可给不同的代理设置不同的分佣比例和邀请码  | ![](README_files/16.jpg)|
| 【正式地址】：需要自行注册账号，然后下载APP绑定自己的邀请码测试，手机电脑均可打开 | [经销代理H5PC管理正式系统](https://baixuu.com/)|
| 【测试地址】：使用系统账号登录即可 | [经销代理H5管理测试系统](http://dd.bxduanju.com/)|
##### 2.1小程序以及后台管理演示

| 柏萱科技官网                           | [柏萱科技官网](http://www.baixuu.com/#/homes) |
| ------------------------------------------ | ------------------------------------------------------------ |
| 完整版体验   | PC管理端、抖音、快手小程序安卓app、苹果APP完整版全功能体验请联系客服 |
| 客服企业微信 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%90%84%E5%B9%B3%E5%8F%B0%E4%BA%8C%E7%BB%B4%E7%A0%81/%E4%BC%81%E4%B8%9A%E5%BE%AE%E4%BF%A1.png) |
| 盼盼短剧-微信小程序，扫码可直接查看项目上线预览效果 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%90%84%E5%B9%B3%E5%8F%B0%E4%BA%8C%E7%BB%B4%E7%A0%81/%E7%9B%BC%E7%9B%BC%E7%9F%AD%E5%89%A7.png) |
| 迅捷剧场-微信小程序，扫码可直接查看项目上线预览效果 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%90%84%E5%B9%B3%E5%8F%B0%E4%BA%8C%E7%BB%B4%E7%A0%81/%E8%BF%85%E6%8D%B7%E5%89%A7%E5%9C%BA%E5%B0%8F%E7%A8%8B%E5%BA%8F.png) |
| 盼盼短剧项目交流QQ群号获取详细资料:977704805 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%90%84%E5%B9%B3%E5%8F%B0%E4%BA%8C%E7%BB%B4%E7%A0%81/QQ%E7%BE%A4.png) |

##### 2.2微信小程序功能介绍效果图


| 功能介绍                           | 演示图片 |
| ------------------------------------------ | ------------------------------------------------------------ |
| 【剧场】：在剧目列表中显示具体的剧目名称、播放数量以及剧目类型和剧集总数，明确告知用户详细信息、可按照对应分类查询           | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/%E5%BC%80%E6%BA%90%E8%B5%84%E6%96%99/wx/%E5%89%A7%E5%9C%BA.jpg)                |
| 【精选】：视频流展示并播放短剧第一集数据   | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/%E5%BC%80%E6%BA%90%E8%B5%84%E6%96%99/wx/%E7%B2%BE%E9%80%89.jpg)                |
| 【福利】：用户签到，看广告领金币做任务，积分商城兑换    | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/%E5%BC%80%E6%BA%90%E8%B5%84%E6%96%99/wx/%E7%A6%8F%E5%88%A9.jpg)                |
| 【追剧】：记录用户在追短剧信息以及历史记录        | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/%E5%BC%80%E6%BA%90%E8%B5%84%E6%96%99/wx/%E8%BF%BD%E5%89%A7.jpg)                |
| 【我的】：主要功能为用户基本信息、VIP会员、账户充值、历史记录和分销系统    | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/%E5%BC%80%E6%BA%90%E8%B5%84%E6%96%99/wx/%E6%88%91%E7%9A%84.jpg)  |
| 【分销管理-分销任务】：分销任务列表查询     | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%B0%8F%E7%A8%8B%E5%BA%8F%E6%88%AA%E5%9B%BE/CPS/%E5%88%86%E9%94%80%E4%BB%BB%E5%8A%A1.jpg) |
| 【分销管理-我的任务】：在分销任务点击参与任务后添加至我的任务     | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%B0%8F%E7%A8%8B%E5%BA%8F%E6%88%AA%E5%9B%BE/CPS/%E6%88%91%E7%9A%84%E4%BB%BB%E5%8A%A1.jpg) |
| 【分销管理-任务详情】：任务详情基本信息，支持分享给微信好友     | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%B0%8F%E7%A8%8B%E5%BA%8F%E6%88%AA%E5%9B%BE/CPS/%E4%BB%BB%E5%8A%A1%E8%AF%A6%E6%83%85.jpg) |
| 【分销管理-分销数据】：分销数据查询，包含团队记录、分成记录、提现记录查询     | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%B0%8F%E7%A8%8B%E5%BA%8F%E6%88%AA%E5%9B%BE/CPS/%E5%88%86%E9%94%80%E6%95%B0%E6%8D%AE.jpg) |
| 【分销管理-分销主页】：分销主页可设置相关的提现账户级查看团队记录、分成记录、提现记录     | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%B0%8F%E7%A8%8B%E5%BA%8F%E6%88%AA%E5%9B%BE/CPS/%E5%88%86%E9%94%80%E4%B8%BB%E9%A1%B5.jpg) |
| 【分销管理-我的团队】：可查看我的一二级团队详情     | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%B0%8F%E7%A8%8B%E5%BA%8F%E6%88%AA%E5%9B%BE/CPS/%E6%88%91%E7%9A%84%E5%9B%A2%E9%98%9F.jpg) |
| 【开通会员】：已对接虚拟支付和微信支付，但如果使用短剧播放器则只能使用虚拟支付，对应虚拟支付道具                          | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%B0%8F%E7%A8%8B%E5%BA%8F%E6%88%AA%E5%9B%BE/%E5%BC%80%E9%80%9A%E4%BC%9A%E5%91%98.jpg)                |
| 【账户充值】：已对接虚拟支付和微信支付，但如果使用短剧播放器则只能使用虚拟支付，对应虚拟支付充值                          | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%B0%8F%E7%A8%8B%E5%BA%8F%E6%88%AA%E5%9B%BE/%E5%85%85%E5%80%BC.jpg)                |
| 【关于我们】：后台管理可以动态设置，主要上传相关协议及说明类文档                          | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%B0%8F%E7%A8%8B%E5%BA%8F%E6%88%AA%E5%9B%BE/%E5%85%B3%E4%BA%8E%E6%88%91%E4%BB%AC.jpg)                |
| 【协议详情】：富文本相关展示内容                          | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%B0%8F%E7%A8%8B%E5%BA%8F%E6%88%AA%E5%9B%BE/%E5%8D%8F%E8%AE%AE%E8%AF%A6%E6%83%85.jpg)                |
| 【账户详情-充值记录】：主要功能为账户余额详情、充值记录                          | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%B0%8F%E7%A8%8B%E5%BA%8F%E6%88%AA%E5%9B%BE/%E8%B4%A6%E6%88%B7%E8%AF%A6%E6%83%85.jpg)                |
| 【账户详情-消费记录】：主要功能为账户余额详情、消费记录                          | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%B0%8F%E7%A8%8B%E5%BA%8F%E6%88%AA%E5%9B%BE/%E8%B4%A6%E6%88%B7%E8%AF%A6%E6%83%85-%E6%B6%88%E8%B4%B9%E8%AE%B0%E5%BD%95.jpg)                |
| 【解锁剧集-充值弹窗】：用户滑动或主动点击到未解锁的剧集时，自动弹出充值弹窗，分为账号充值和开通VIP                          | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%B0%8F%E7%A8%8B%E5%BA%8F%E6%88%AA%E5%9B%BE/%E8%A7%A3%E9%94%81%E5%89%A7%E9%9B%86-%E5%85%85%E5%80%BC%E5%BC%B9%E7%AA%97.png)               |
| 【剧目详情】：查询剧目详细信息                          | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%B0%8F%E7%A8%8B%E5%BA%8F%E6%88%AA%E5%9B%BE/%E5%89%A7%E7%9B%AE%E8%AF%A6%E6%83%85.jpg)                |
| 【剧目详情-演员信息】：查询演员信息详细信息                          | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%B0%8F%E7%A8%8B%E5%BA%8F%E6%88%AA%E5%9B%BE/%E6%BC%94%E5%91%98%E4%BF%A1%E6%81%AF.jpg)               |

##### 2.3柏萱科技短剧SAAS管理平台效果截图

| 功能介绍                          | 部分演示图片 |
| ------------------------------------------ | ------------------------------------------------------------ |
| 【新增-签到系统】：支持配置签到设置、积分商城设置及提现等相关操作 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/%E5%BC%80%E6%BA%90%E8%B5%84%E6%96%99/pc/%E7%AD%BE%E5%88%B0%E7%B3%BB%E7%BB%9F.png) |
| 【新增-抖音媒资】：支持上传同步、提交审核、剧集编辑、价格设置、视频管理 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/%E5%BC%80%E6%BA%90%E8%B5%84%E6%96%99/pc/%E6%8A%96%E9%9F%B3%E5%AA%92%E8%B5%84.png) |
| 【新增-快手媒资】：支持上传同步、提交审核、剧集编辑、价格设置、视频管理 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/%E5%BC%80%E6%BA%90%E8%B5%84%E6%96%99/pc/%E5%BF%AB%E6%89%8B%E5%AA%92%E8%B5%84.png) |
| 【改版-微信媒资】：支持上传同步、提交审核、剧集编辑、价格设置、视频管理 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/%E5%BC%80%E6%BA%90%E8%B5%84%E6%96%99/pc/%E5%BE%AE%E4%BF%A1%E5%AA%92%E8%B5%84.png) |
| 【系统配置-基础配置】：配置阿里云存储OSS基本参数，配置即用 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/%E7%B3%BB%E7%BB%9F%E9%85%8D%E7%BD%AE-%E5%9F%BA%E7%A1%80%E9%85%8D%E7%BD%AE.jpg) |
| 【系统配置-平台配置】：配置小程序访问配置基本参数，配置即用 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/%E7%B3%BB%E7%BB%9F%E9%85%8D%E7%BD%AE-%E5%B9%B3%E5%8F%B0%E9%85%8D%E7%BD%AE.jpg) |
| 【系统配置-支付配置】：配置微信支付和虚拟支付基本参数，配置即用 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/%E7%B3%BB%E7%BB%9F%E9%85%8D%E7%BD%AE-%E6%94%AF%E4%BB%98%E9%85%8D%E7%BD%AE.jpg) |
| 【影片管理-视频管理】：上传管理视频，上传之后支持同步至媒资管理 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/%E5%BD%B1%E7%89%87%E7%AE%A1%E7%90%86-%E8%A7%86%E9%A2%91%E7%AE%A1%E7%90%86.jpg) |
| 【影片管理-剧目提审】：剧目提审新增之后支持将媒资管理中的剧目同步至管理平台，支持从平台提交至媒资管理审核 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/%E5%BD%B1%E7%89%87%E7%AE%A1%E7%90%86-%E5%89%A7%E7%9B%AE%E6%8F%90%E5%AE%A1.jpg) |
| 【剧目提审-剧集编辑】：剧目可编辑的信息为剧目基本信息、剧目设置、短剧详情设置 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/%E5%89%A7%E7%9B%AE%E6%8F%90%E5%AE%A1-%E5%89%A7%E9%9B%86%E7%BC%96%E8%BE%91.jpg) |
| 【剧目提审-剧集管理】：主要功能为替换审核剧集、设置剧集单价、播放、收藏、转发、点赞相关数据 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/%E5%89%A7%E7%9B%AE%E6%8F%90%E5%AE%A1-%E5%89%A7%E9%9B%86%E7%AE%A1%E7%90%86.jpg) |
| 【推广任务】：创建维护需要分销推广的剧目 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/PCCPS/%E6%8E%A8%E5%B9%BF%E4%BB%BB%E5%8A%A1.png) |
| 【推广数据】：查看推广相关的业务数据 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/PCCPS/%E6%8E%A8%E5%B9%BF%E6%95%B0%E6%8D%AE.png) |
| 【推广记录】：查看用户的推广记录 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/PCCPS/%E6%8E%A8%E5%B9%BF%E8%AE%B0%E5%BD%95.png) |
| 【提现记录】：用户提现后可从后台给用户提现 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/PCCPS/%E6%8F%90%E7%8E%B0%E8%AE%B0%E5%BD%95.png) |
| 【分成记录】：分销产生的分成记录 |![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/PCCPS/%E5%88%86%E6%88%90%E8%AE%B0%E5%BD%95.png) |
| 【影片分类】：配置剧目分类 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/%E5%BD%B1%E7%89%87%E5%88%86%E7%B1%BB.jpg) |
| 【协议管理】：配置协议相关资料信息 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/%E5%8D%8F%E8%AE%AE%E7%AE%A1%E7%90%86.jpg) |
| 【功能管理】：配置功能管理列表相关功能 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/%E5%8A%9F%E8%83%BD%E7%AE%A1%E7%90%86.jpg) |
| 【订单管理-充值管理】：查询账户充值记录 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/%E5%85%85%E5%80%BC%E7%AE%A1%E7%90%86.jpg) |
| 【订单管理-VIP充值】：VIP充值记录查询 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/%E7%B3%BB%E7%BB%9F%E9%85%8D%E7%BD%AE-%E5%9F%BA%E7%A1%80%E9%85%8D%E7%BD%AE.jpg) |
| 【订单管理-消费订单】：用户充值账户余额之后，看剧消费产生的消费的订单 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/%E6%B6%88%E8%B4%B9%E8%AE%A2%E5%8D%95.jpg) |
| 【充值套餐】：配置账户充值基本参数，支持设置金额，充值比例由虚拟支付处配置 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/%E5%85%85%E5%80%BC%E5%A5%97%E9%A4%90.jpg) |
| 【会员管理】：查询会员基本详细信息，如账户余额，消费相关数据 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/%E4%BC%9A%E5%91%98%E7%AE%A1%E7%90%86.jpg) |
| 【VIP套餐-权益设置】：配置VIP用户可以获得的相关权益 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/VIP%E5%A5%97%E9%A4%90-%E6%9D%83%E7%9B%8A%E8%AE%BE%E7%BD%AE.jpg) |
| 【VIP套餐-套餐管理】：配置道具列表参数，配置后支持推送至虚拟支付道具管理 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/PC%E7%AE%A1%E7%90%86%E7%AB%AF%E6%88%AA%E5%9B%BE/VIP%E5%A5%97%E9%A4%90-%E5%A5%97%E9%A4%90%E7%AE%A1%E7%90%86.jpg) |




#### 3.安装教程 

1.  如果是自己的小程序，或安卓APP则需要配置基础信息后才可以运行
2.  可以使用我们的小程序配置进行演示
3.  操作手册及相关文档说明请加群获取

**开源版文档**：盼盼短剧项目交流QQ群号获取详细资料:977704805,请加群后领取

| 官网                           | [官网](http://www.baixuu.com/#/homes) |
| ------------------------------------------ | ------------------------------------------------------------ |
| 盼盼短剧项目交流QQ群号获取详细资料:977704805 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%90%84%E5%B9%B3%E5%8F%B0%E4%BA%8C%E7%BB%B4%E7%A0%81/QQ%E7%BE%A4.png) |


#### 4.必看说明

1.  前端微信小程序需要配置基本参数后才可以运行
2.  如果是自己的小程序需要运行后播放视频，需要具备微短剧类目，已审核通过的剧目信息才可以
3.  操作手册及相关文档说明请加群获取
4.  微信小程序版本是早期的版本，不是最新的，且要运行项目需要授权，请联系客服
5.  H5版本属于早期版本不包含分销等相关功能，下载后直接运行即可，均只是前端开源
6.  安卓APP配置项较多，详情请联系客服


#### 5.开源须知

- 开源版uniApp源码仅允许用于个人学习研究使用.


- 禁止将本开源的代码和资源进行任何形式任何名义的改造或出售.


- 本产品已申请软件著作权，限制商用，如果需要商业使用请联系我们，添加企业客服微信或者加入QQ群，商用可提供uniApp源码、后台管理端源码、后台源码或者是其他产品服务类型皆可

| 商用请联系客服企业微信                           | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%90%84%E5%B9%B3%E5%8F%B0%E4%BA%8C%E7%BB%B4%E7%A0%81/%E4%BC%81%E4%B8%9A%E5%BE%AE%E4%BF%A1.png) |
| ------------------------------------------ | ------------------------------------------------------------ |
| 盼盼短剧项目交流QQ群号获取详细资料:977704805 | ![](https://baixoss.oss-cn-shenzhen.aliyuncs.com/bx_video/panpan/%E5%90%84%E5%B9%B3%E5%8F%B0%E4%BA%8C%E7%BB%B4%E7%A0%81/QQ%E7%BE%A4.png) |


#### 6.标准版更新记录

###### **V4.4经销商系统发布上线**

<u>2026.01.31</u>

1.【新增】经销商代理管理系统，独立代理后台管理

2.【新增】经销商代理管理系统PC管理端、小程序管理端、H5管理端

3.【新增】优化已知BUG

###### **V4.3新版H5上线**

<u>2025.12.22</u>

1.【新增】新版H5上线，打通IOS、安卓、H5三端互通

2.【新增】安卓APP优化登录逻辑，取消自动更新版本功能

3.【新增】优化已知BUG

###### **V4.2安卓三方版本更新**

<u>2025.12.16</u>

1.【新增】三方系统对接-任务、游戏系统对接6个

2.【新增】安卓支付宝登录、微信授权登录

3.【新增】优化已知BUG

###### **V4.1苹果IOS版本更新**

<u>2025.10.24</u>

1.【新增】苹果支付

2.【新增】修复优化已知BUG

3.【新增】更新专属双端协议

###### **V4.0苹果IOS版本更新**

<u>2025.10.9</u>

1.【新增】苹果IOS端APP

2.【新增】打通安卓、苹果系统双端会员体系

3.【新增】支付宝、微信、验证码登录

4.【优化】优化BUG及用户体验
###### **V3.2达人入驻版本更新**

<u>2025.7.7</u>

1.【新增】管理端达人入驻注册功能

2.【新增】达人管理、财务中心，平台与达人可按照比例对应进行分成

3.【新增】安卓app微信新版提现

4.【优化】优化BUG及用户体验
###### **V3.1功能更新**

<u>2025.3.10</u>

1.【新增】微信短剧播放器

2.【新增】安卓APP新增分销功能

3.【新增】优化已知问题


###### **V3.0安卓APP发布**

<u>2025.1.1</u>

1.【新增】剧集自动播放

2.【新增】自研短剧播放器

3.【新增】接入广告平台穿山甲、优量汇、快手、百度

4.【新增】微信、支付宝支付以及提现到账功能

5.【新增】VIP充值、解锁剧集、去广告

6.【新增】签到功能

7.【新增】分享至朋友圈微信功能


###### **V2.1发布**

<u>2024.11.11</u>

1.【新增】新增微信扫码绑定分销功能

2.【优化】播放业务逻辑

3.【优化】快手tabbar界面更新

4.【新增】快手小程序已上架


###### **V2.0发布**

<u>2024.09.14</u>

1.【新增】微信、快手支持签到功能

2.【新增】抖音媒资系统、快手媒资系统

3.【新增】抖音新增CPS分销管理功能、分销任务、数据、主页、推广相关功能

4.【新增】快手新增CPS分销管理功能、分销任务、数据、主页、推广相关功能

5.【新增】抖音：抖音支付、微信支付、支付宝支付

6.【新增】快手：微信支付、支付宝支付

7.【优化】微信UI界面优化

###### **V1.2.3发布**

<u>2024.07.31</u>

1.【抖音小程序】支持运行至抖音小程序，优化视频组件播放功能

2.【微信小程序】新增分销管理功能、分销任务、数据、主页、推广相关功能

3.【PC管理端】新增CPS分销管理功能、分销任务、数据、主页、推广相关功能

###### **V1.2.2发布**

<u>2024.07.25</u>

1.【H5】更新支持微信支付

2.【H5】剧集解锁优化

3.【H5】视频播放优化

4.【微信小程序】首页新增轮播图功能

5.【微信小程序】界面UI优化

###### **V1.2.1发布**

<u>2024.07.17</u>

1.【H5】更新根据设备ID自动注册用户去掉原来用户需要输入账号才能登录的功能

2.【H5】剧场底部样式调整

3.【H5】播放剧集优化

4.【更新】短剧支持H5浏览器

5.【更新】自研短剧播放器更新

<u>2024.07.02</u>

###### **V1.1.10发布**

1.【新增】账户充值、开通VIP以及充值弹窗仅在安卓平台显示

2.【说明】微信IOS平台用户不支持虚拟支付，即相关功能也不能对该用户显示，否则将会被封禁搜索以及禁止IOS用户进入小程序

3.【更新】配置项说明

<u>2024.06.26</u>

###### **V1.1.9发布**

1.修复了精选页面无法暂停的问题


<u>2024.06.23</u>

###### **V1.1.8发布**

1.优化历史记录信息

2.优化底部tab栏显示问题

3.整合历史资源，记录发布资源

4.新增《用户协议》、《隐私协议》、《会员服务协议》

5.新增异常反馈及联系客服入口


<u>2024.06.15</u>

###### **V1.1.7发布**

1.发布SAAS化后第二个产品迅捷剧场，审核中

2.优化我的页面UI设计

3.解决历史数据加载不及时问题


<u>2024.06.10</u>

###### **V1.1.6发布**

1.解决在用户开通VIP是需要提示本剧场的所有剧目总数

2.优化用户在进入剧场时，拿不到缓存数据的异常问题

3.系统优化加载过慢，导致黑屏等相关问题


<u>2024.06.1</u>

###### **V1.1.5发布**

1.新增账户详情，可查询历史交易记录，以及充值记录

2.盼盼短剧正式发布

3.对接媒资管理系统


<u>2024.05.27</u>

###### **V1.1.4发布**

1.新增用户购买剧集逻辑

2.新增用户开通VIP后免费观看剧集逻辑

3.系统优化加载过慢


<u>2024.05.22</u>

###### **V1.1.3发布**

1.对接调试虚拟支付，上传道具

2.对接调试虚拟支付，发布道具

3.解决虚拟支付无法付款问题


<u>2024.05.18</u>

###### **V1.1.2发布**

1.新增虚拟支付

2.新增用户开通VIP

2.新增用户账户充值功能


<u>2024.05.11</u>

###### **V1.1.1发布**

1.对接调试虚拟支付，上传道具

2.对接调试虚拟支付，发布道具

3.解决虚拟支付无法付款问题


<u>2024.04.28</u>

###### **V1.1.0发布**

1.前端对接短剧播放器插件

2.接通短剧播放器插件进入播放器界面进行播放，逻辑优化

3.获取剧目授权

4.接入充值弹窗


<u>2024.04.25</u>

###### **V1.0.7发布**

1.接通视频流插件功能

2.优化已知BUG

3.后台管理第一个版本上线


<u>2024.04.20</u>

###### **V1.0.6发布**

1.前端优化剧目列表UI设计界面

2.联调微信支付功能

3.解决微信支付回调错误BUG


<u>2024.04.11</u>

###### **V1.0.5发布**

1.前端优化整体UI设计界面

2.新增微信支付功能


<u>2024.03.22</u>

###### **V1.0.4发布**

1.新增VIP会员页面

2.新增账户充值页面

3.优化用户注册时重复注册BUG

4.解决剧场分类无法点击问题

5.解决分类渲染不及时拿不到缓存相关问题


<u>2024.02.20</u>

###### **V1.0.3发布**

1.新增追剧

2.新增追剧历史

3.新增追剧列表接口对接及渲染


<u>2023.11.23</u>

###### **V1.0.2发布**

1.新增剧场剧目列表渲染

2.新增剧场列表

3.新增剧场列表刷新逻辑

4.下拉刷新，触底刷新切换分类刷新


<u>2023.10.04</u>

###### **V1.0.1发布**

1.新增剧场

2.新增剧场分类调整

3.新增频道及分类筛选

4.V1.0.0全新升级发布，整合资源发布上线


<u>2023.06.04</u>

###### **V1.0.0发布**
