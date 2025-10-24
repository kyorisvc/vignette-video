package org.jeecg.modules.basics.allocat.controller;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.modules.basics.allocat.entity.AllocatPromotion;
import org.jeecg.modules.basics.allocat.mapper.AllocatPromotionMapper;
import org.jeecg.modules.basics.allocat.service.IAllocatPromotionService;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Optional;

@Slf4j
@Api(tags = "配置中心-基础配置-推广配置")
@RestController
@RequestMapping("/allocat/promotion")
public class AllocatPromotionController {

    @Resource
    private AllocatPromotionMapper allocatPromotionMapper;
    @Resource
    private IAllocatPromotionService promotionService;

    @ApiOperation(value = "配置中心-基础配置-推广配置", notes = "配置中心-基础配置-推广配置查询")
    @GetMapping
    public Result<?> queryPageList(AllocatPromotion allocatPromotion,
                                   @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                   @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                   HttpServletRequest req) {
        QueryWrapper<AllocatPromotion> queryWrapper = QueryGenerator.initQueryWrapper(allocatPromotion, req.getParameterMap());
        String sysOrgCode = allocatPromotion.getSysOrgCode();
        if (StrUtil.isBlank(sysOrgCode)) {
            sysOrgCode = ObtainUserUtils.getUser().getOrgCode();
            queryWrapper.likeRight("sys_org_code", sysOrgCode);
        }
        Page<AllocatPromotion> page = new Page<>(pageNo, pageSize);
        IPage<AllocatPromotion> pageList = allocatPromotionMapper.selectPage(page, queryWrapper);
        return Result.OK(pageList);
    }

    @ApiOperation(value = "配置中心-基础配置-推广配置", notes = "配置中心-基础配置-推广配置新增")
    @PostMapping("/save")
    public Result<?> addOne(@RequestBody AllocatPromotion allocatPromotion) {
        promotionService.save(allocatPromotion);
        return Result.ok();
    }

    @ApiOperation(value = "配置中心-基础配置-推广配置", notes = "配置中心-基础配置-推广配置编辑")
    @PostMapping("/edit")
    public Result<?> edit(@RequestBody AllocatPromotion allocatPromotion) {
        Optional.ofNullable(allocatPromotion.getId()).orElseThrow(() -> new JeecgBootException("请指定编辑主体"));
        allocatPromotionMapper.updateById(allocatPromotion);
        return Result.ok();
    }

    @ApiOperation(value = "配置中心-基础配置-推广配置", notes = "配置中心-基础配置-推广配置详情查询")
    @GetMapping("/detail/{departId}")
    public Result<?> deleteByOrgCode(@PathVariable String departId) {
        return Result.ok(promotionService.detailByDepartId(departId));
    }
}
