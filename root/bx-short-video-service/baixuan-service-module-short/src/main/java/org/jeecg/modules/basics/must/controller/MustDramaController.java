package org.jeecg.modules.basics.must.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.modules.basics.must.service.IMustDramaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@Api(tags = "剧目信息")
@RestController
@RequestMapping("/film/filmDrama")
@Slf4j
public class MustDramaController {

    @Resource
    private IMustDramaService mustService;


    @ApiOperation(value = "剧目管理-获取剧目选项", notes = "剧目管理-获取剧目选项")
    @GetMapping(value = "/options")
    public Result<?> dramaOptions(String platform) {
        //1=微信，2=快手，3=抖音，4=H5/APP
        return Result.ok(mustService.drama4options(platform));
    }


}
