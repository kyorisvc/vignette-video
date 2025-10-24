package org.jeecg.modules.basics.common.callback;

import org.springframework.web.bind.annotation.*;

/**
 * @Title:
 * @author: c_huan
 * @date: 2024/5/20 0020 21:07
 * @Version: 1.0
 * @apiNote: 微信事件回调，比如剧目的审核或者媒资的上传后的状态
 * <p>
 * 文档地址：https://developers.weixin.qq.com/miniprogram/dev/framework/server-ability/message-push.html#%E5%BC%80%E5%8F%91%E8%80%85%E6%9C%8D%E5%8A%A1%E5%99%A8%E6%8E%A5%E6%94%B6%E6%B6%88%E6%81%AF%E6%8E%A8%E9%80%81
 */
@RestController
@RequestMapping("/noauth/callback")
public class WechatEventCallback {

    // 1.需要一个Get请求接口，该接口用于微信对接口地址的验证
    // 2.配置小程序管理后台，完善里面的表单;点击确定之后，微信服务器就会像填写的地址发送Get请求
    // 3.接收到请求之后，需要使用文档上面的算法验签，验签通过之后，再返回上一步请求中携带的echostr参数字符串即可

    /**
     * 举例：假设填写的URL="https://www.qq.com/revice"， Token="AAAAA"。
     * <p>
     * 推送的URL链接：https://www.qq.com/revice?signature=f464b24fc39322e44b38aa78f5edd27bd1441696&echostr=4375120948345356249&timestamp=1714036504&nonce=1514711492
     * 将token、timestamp、nonce三个参数进行字典序排序，排序后结果为:["1514711492","1714036504","AAAAA"]。
     * 将三个参数字符串拼接成一个字符串："15147114921714036504AAAAA"
     * 进行sha1计算签名：f464b24fc39322e44b38aa78f5edd27bd1441696
     * 与URL链接中的signature参数进行对比，相等说明请求来自微信服务器，合法。
     * 构造回包返回微信，回包消息体内容为URL链接中的echostr参数4375120948345356249。
     *
     * @param signature
     * @param echostr
     * @param timestamp
     * @param nonce
     * @return
     */
    @GetMapping("/revice")
    public String wechatSign(@RequestParam("signature") String signature, @RequestParam("echostr") String echostr,
                             @RequestParam("timestamp") String timestamp, @RequestParam("nonce") String nonce) {
        // TODO bx: 微信事件推送验证
        return echostr;
    }

    @PostMapping("/revice")
    public String wechatEventPush() {
        // TODO bx: 微信事件推送业务
        return "success";
    }
}
