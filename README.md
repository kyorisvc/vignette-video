# 名称：盼盼短剧
# 平台：微信小程序
# 演示扫左侧小程序，商务合作或开发交流扫右侧微信
![随时](README_files/1.png)![](README_files/2.png)
![](README_files/1.jpg)![](README_files/2.jpg)![](README_files/3.jpg)![](README_files/4.jpg)

<h1 align="center" style="margin: 30px 0 30px; font-weight: bold;">linfeng-community 开源版</h1>
<h4 align="center">基于SpringBoot+MybatisPlus+Shiro+Quartz+WebSocket+jwt+Redis+Vue+Uniapp的前后端分离的社交论坛问答发帖/BBS项目</h4>

 [官网](https://net.linfeng.tech) |[用户端演示](https://gitee.com/virus010101/linfeng-community/raw/master/images/er.jpg) | [后台演示](https://dev.linfeng.tech) | [交流群](https://gitee.com/virus010101/linfeng-community/raw/master/images/qrcode.jpg) | [文档](https://www.kancloud.cn/linfengkj/linfeng_community/2754703) | [版本区别](https://net.linfeng.tech/version/version.html) | [Github](https://github.com/virus010101/linfeng-community) 

#### 1.介绍

林风社交论坛uniapp**小程序/H5/APP版本**是基于SpringBoot，MybatisPlus，Shiro，Quartz，jwt，Websocket，Redis，Vue，Uniapp的前后端分离的社交论坛问答发帖/BBS，SNS项目。 项目分为Uniapp用户端（**兼容H5、微信小程序、APP端**）和Vue后台管理端（包括完整的权限处理）， 基于以下技术栈开发：SpringBoot、MybatisPlus、Shiro、Quartz、jwt、websocket、Redis、Vue、Uniapp、MySQL。

包括：图文帖，长文贴，短视频，圈子，私聊，微信支付（小程序/H5/app），付费贴，积分签到，钱包充值，积分余额兑换，话题标签，抽奖大转盘，手机号邮箱登录，虚拟用户发帖，举报，第三方广告，会员模块，即时通讯IM ，好友模块，投票，打赏，用户经验等级等丰富功能，直接看演示更直观↓↓↓↓↓

***后台前端的代码在 src\main\resources\static\linfeng-community-vue目录下！***

***用户端的前端代码在 src\main\resources\static\linfeng-community-uniapp-ky 目录下！***

代码三端均提供开源版供学习（**SQL文件在群文件中**）

**官网**：[林风社交论坛官网](https://net.linfeng.tech)     



#### 2.软件演示

##### 2.1用户端演示版本

演示站点为标准版（h5、app端输入任意手机号即可注册登录体验）

![移动端H5二维码](https://gitee.com/virus010101/linfeng-community/raw/master/images/er.jpg)

或者  H5端访问：https://h5.linfeng.tech      微信小程序:  搜索”林风bbs“

微信公众号：“柏萱剧场”

| 官网/备用官网                              | https://net.linfeng.tech                                                                              https://www.linfengtech.cn |
| ------------------------------------------ | ------------------------------------------------------------ |
| 管理后台演示地址：                         | https://dev.linfeng.tech                                     |
| 开源版功能清单：                           | https://net.linfeng.tech/version/version.html                |
| 关注公众号"柏萱剧场"体验微信公众号版本演示 | ![输入图片说明](https://gitee.com/virus010101/linfeng-community/raw/master/images/gongzhonghao.jpg) |



  [查看开源版功能清单](https://net.linfeng.tech/version/version.html)



##### 2.2移动端效果截图

<img src="https://gitee.com/virus010101/linfeng-community/raw/master/images/showPic11.png"/>



![](https://gitee.com/virus010101/linfeng-community/raw/master/images/showPic12.png)



![](https://gitee.com/virus010101/linfeng-community/raw/master/images/showPic13.png)

![](https://gitee.com/virus010101/linfeng-community/raw/master/images/showPic14.png)

![](https://gitee.com/virus010101/linfeng-community/raw/master/images/showPic15.png)

![](https://gitee.com/virus010101/linfeng-community/raw/master/images/showPic16.png)

##### 2.3后台管理端效果截图

后台管理系统标准版演示站点：

https://dev.linfeng.tech

演示账号：自带

（**注意**：如果多人同时登录同一账号，已登录在线用户会被挤出）

开源版技术栈：Vue2+ElementUI

标准版技术栈：Vue3+Element-Plus

![](https://gitee.com/virus010101/linfeng-community/raw/master/images/showPic05.png)

![](https://gitee.com/virus010101/linfeng-community/raw/master/images/showPic25.png)

![](https://gitee.com/virus010101/linfeng-community/raw/master/images/showPic06.png)

![](https://gitee.com/virus010101/linfeng-community/raw/master/images/showPic08.png)

![](https://gitee.com/virus010101/linfeng-community/raw/master/images/showPic10.png)

![](https://gitee.com/virus010101/linfeng-community/raw/master/images/showPic23.png)



#### 3.安装教程 

1.  配置数据库和redis。先启动redis，再启动后端api服务
2.  数据库请使用MySQL5.7或以上版本。sql文件请点个star后再加群获取
3.  配置后台前端  先npm install 下载依赖后，再npm run dev即可
4.  用户端代码先utils/config.js下配置后端接口 再npm install 安装依赖，然后在HbuilderX中启动项目
5.  具体配置可以参考文档

**林风社交论坛项目标准版文档地址**：https://www.kancloud.cn/linfengkj/linfeng_community/2754703

**开源版文档**：QQ群文档

项目地址：

https://gitee.com/virus010101/linfeng-community

https://github.com/virus010101/linfeng-community

另一个新项目：**婚恋交友系统**（linfeng-love）开源版仓库：https://gitee.com/yuncoder001/linfeng-love

#### 4.必看说明

1.**后台前端的代码**在 **src\main\resources\static\linfeng-community-vue** 目录下！

2.**用户端的前端代码**在 **src\main\resources\static\linfeng-community-uniapp-ky** 目录下！

3.**代码三端均发布了开源版**。**演示站点的是标准版，不是开源版。**

**标准版和开源版的区别**：

https://net.linfeng.tech/version/version.html

开源版效果：

 [查看开源版移动端效果图](https://pic.linfeng.tech/test/20230724/7bace9859cef4e2ca4a23a4a687a248e.gif)

了解更多请查看：

[林风社交论坛官网](https://net.linfeng.tech) 

或关注微信公众号：【柏萱剧场】【柏萱奇迹】

或关注微信小程序：【盼盼短剧】【迅捷剧场】

4.SQL文件开源的，在QQ群，开源不易，**请左上角star后备注gitee的用户名加QQ群（640700429）获取**

<img src="https://gitee.com/virus010101/linfeng-community/raw/master/images/qrcode.jpg" style="zoom:25%;" />




#### 5.开源须知

- 开源版仅允许用于个人学习研究使用.


- 禁止将本开源的代码和资源进行任何形式任何名义的改造或出售.


- 本产品已申请软件著作权，限制商用，如果需要商业使用请联系我们，二维码如上.




#### 6.标准版更新记录

**当前版本V1.15.0**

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
