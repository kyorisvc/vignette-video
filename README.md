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

微信公众号：“林风科技”

| 官网/备用官网                              | https://net.linfeng.tech                                                                              https://www.linfengtech.cn |
| ------------------------------------------ | ------------------------------------------------------------ |
| 管理后台演示地址：                         | https://dev.linfeng.tech                                     |
| 开源版功能清单：                           | https://net.linfeng.tech/version/version.html                |
| 关注公众号"林风科技"体验微信公众号版本演示 | ![输入图片说明](https://gitee.com/virus010101/linfeng-community/raw/master/images/gongzhonghao.jpg) |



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

或关注微信公众号：“林风科技”

4.SQL文件开源的，在QQ群，开源不易，**请左上角star后备注gitee的用户名加QQ群（640700429）获取**

<img src="https://gitee.com/virus010101/linfeng-community/raw/master/images/qrcode.jpg" style="zoom:25%;" />




#### 5.开源须知

- 开源版仅允许用于个人学习研究使用.


- 禁止将本开源的代码和资源进行任何形式任何名义的改造或出售.


- 限制商用，如果需要商业使用请联系我们，二维码如上.



#### 6.标准版更新记录


**当前版本V1.15.0**

###### **V1.2.1发布**

1.新增防止重复提交注解

2.扩大匿名访问权限

3.优化小程序登录

4.新增后台前端面板统计数据

5.移动端用户手机号脱敏处理

6.新增帖子上下架处理



<u>2023.04.04</u>

###### **V1.0.0发布**

 1.优化私聊模块
