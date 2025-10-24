package org.jeecg.modules.basics.allocat.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.modules.basics.allocat.entity.AllocateCarousel;
import org.jeecg.modules.basics.allocat.service.AllocateCarouselService;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

@Slf4j
@Api(tags="轮播管理")
@RestController
@RequestMapping("/allocat/allocatCarousel")
public class AllocateCarouselController {

    @Resource
    private AllocateCarouselService allocateCarouselService;

    @AutoLog(value = "添加轮播")
    @PostMapping("/add")
    @ApiOperation(value = "添加轮播")
    public Result<?> addCarousel(@RequestBody AllocateCarousel allocateCarousel,
            @RequestHeader(value = "X-Tenant-Id") Integer tenantId) {
        allocateCarousel.setCreateTime(new Date());
        allocateCarousel.setCreateBy(ObtainUserUtils.getUserName());
        allocateCarousel.setDelFlag(CommonConstant.DEL_FLAG_0);
        allocateCarousel.setSysOrgCode(ObtainUserUtils.getUser().getOrgCode());
        if (allocateCarousel.getStatus() == null) {
            allocateCarousel.setStatus(0);
        }
        if (tenantId == null) {
            return Result.error("租户id不能为空");
        }
        allocateCarousel.setTenantId(tenantId);
        return allocateCarouselService.save(allocateCarousel) ? Result.ok("添加成功") : Result.error("添加失败");
    }

    @AutoLog(value = "删除轮播")
    @PostMapping("/delete")
    @ApiOperation(value = "删除轮播")
    public Result<?> deleteCarousel(@RequestBody AllocateCarousel allocateCarousel) {
        return allocateCarouselService.removeById(allocateCarousel.getId()) ? Result.ok("删除成功") : Result.error("删除失败");
    }

    //分页查询
    @AutoLog(value = "分页查询轮播")
    @PostMapping("/list")
    @ApiOperation(value = "分页查询轮播")
    public Result<?> queryPageListCarousel(AllocateCarousel allocateCarousel,
                                           @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                           @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                           HttpServletRequest req) {
        QueryWrapper<AllocateCarousel> queryWrapper = QueryGenerator.initQueryWrapper(allocateCarousel, req.getParameterMap());
        Page<AllocateCarousel> page = new Page<>(pageNo, pageSize);
        queryWrapper.likeRight("sys_org_code",ObtainUserUtils.getUser().getOrgCode());
        IPage<AllocateCarousel> pageList = allocateCarouselService.page(page, queryWrapper);
        List<AllocateCarousel> records = pageList.getRecords();
        for (AllocateCarousel record : records) {
            record.setIdentifierStr(record.getIdentifier() + "");
            record.setStatusStr(record.getStatus() + "");
        }
        return Result.ok(pageList);
    }

    //修改轮播
    @AutoLog(value = "修改轮播")
    @PostMapping("/edit")
    @ApiOperation(value = "修改轮播")
    public Result<?> editCarousel(@RequestBody AllocateCarousel allocateCarousel) {
        allocateCarousel.setUpdateTime(new Date());
        allocateCarousel.setUpdateBy(ObtainUserUtils.getUserName());
        return allocateCarouselService.updateById(allocateCarousel) ? Result.ok("修改成功") : Result.error("修改失败");
    }

    //通过id查询轮播
    @AutoLog(value = "通过id查询轮播")
    @GetMapping(value = "/queryById")
    @ApiOperation(value = "通过id查询轮播")
    public Result<?> queryCarouselById(@RequestParam(name = "id", required = true) String id) {
        AllocateCarousel allocateCarousel = allocateCarouselService.getById(id);
        if (allocateCarousel == null) {
            return Result.error("未找到对应数据");
        }
        allocateCarousel.setIdentifierStr(allocateCarousel.getIdentifier() + "");
        allocateCarousel.setStatusStr(allocateCarousel.getStatus() + "");
        return Result.ok(allocateCarousel);
    }

    //批量删除
    @AutoLog(value = "批量删除轮播")
    @PostMapping(value = "/deleteBatch")
    @ApiOperation(value = "批量删除轮播")
    public Result<?> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.allocateCarouselService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.ok("批量删除成功！");
    }

    //获得所以轮播图片和对应剧目id
    @AutoLog(value = "获得所有轮播图片和对应剧目id")
    @GetMapping(value = "/getCarousel")
    @ApiOperation(value = "获得所有轮播图片和对应剧目id")
    public Result<?> getCarousel() {
        List<AllocateCarousel> list = allocateCarouselService.list();
        for (AllocateCarousel allocateCarousel : list) {
            allocateCarousel.setIdentifierStr(allocateCarousel.getIdentifier() + "");
            allocateCarousel.setStatusStr(allocateCarousel.getStatus() + "");
        }
        //排序
        list.sort(Comparator.comparingInt(AllocateCarousel::getSort));
        return Result.ok(list);
    }
}
