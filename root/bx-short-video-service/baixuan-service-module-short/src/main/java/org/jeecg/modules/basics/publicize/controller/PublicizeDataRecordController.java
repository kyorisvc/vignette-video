package org.jeecg.modules.basics.publicize.controller;

import java.util.Arrays;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import cn.hutool.core.util.StrUtil;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.modules.basics.allocat.util.ObtainUserUtils;
import org.jeecg.modules.basics.publicize.entity.PublicizeDataRecord;
import org.jeecg.modules.basics.publicize.service.IPublicizeDataRecordService;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.system.base.controller.JeecgController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * @Description: 推广数据记录
 * @Author: jeecg-boot
 * @Date: 2024-07-19
 * @Version: V1.0
 */
@Slf4j
@Api(tags = "推广数据记录")
@RestController
@RequestMapping("/publicize/publicizeDataRecord")
public class PublicizeDataRecordController extends JeecgController<PublicizeDataRecord, IPublicizeDataRecordService> {
    @Autowired
    private IPublicizeDataRecordService publicizeDataRecordService;

    /**
     * 分页列表查询
     *
     * @param publicizeDataRecord
     * @param pageNo
     * @param pageSize
     * @param req
     * @return
     */
    @AutoLog(value = "推广数据记录-分页列表查询")
    @ApiOperation(value = "推广数据记录-分页列表查询", notes = "推广数据记录-分页列表查询")
    @GetMapping(value = "/list")
    public Result<?> queryPageList(PublicizeDataRecord publicizeDataRecord,
                                   @RequestParam(name = "pageNo", defaultValue = "1") Integer pageNo,
                                   @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                   HttpServletRequest req) {
        QueryWrapper<PublicizeDataRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.likeRight(StrUtil.isNotBlank(publicizeDataRecord.getSearchValue()), "member_id", publicizeDataRecord.getSearchValue())
                .or().likeRight(StrUtil.isNotBlank(publicizeDataRecord.getSearchValue()), "member_name", publicizeDataRecord.getSearchValue())
                .or().likeRight(StrUtil.isNotBlank(publicizeDataRecord.getSearchValue()), "drama_name", publicizeDataRecord.getSearchValue());
        queryWrapper.likeRight("sys_org_code", ObtainUserUtils.getUser().getOrgCode());
        Page<PublicizeDataRecord> page = new Page<PublicizeDataRecord>(pageNo, pageSize);
        IPage<PublicizeDataRecord> pageList = publicizeDataRecordService.page(page, queryWrapper);
        return Result.OK(pageList);
    }

    /**
     * 添加
     *
     * @param publicizeDataRecord
     * @return
     */
    @AutoLog(value = "推广数据记录-添加")
    @ApiOperation(value = "推广数据记录-添加", notes = "推广数据记录-添加")
    @PostMapping(value = "/add")
    public Result<?> add(@RequestBody PublicizeDataRecord publicizeDataRecord) {
        publicizeDataRecordService.save(publicizeDataRecord);
        return Result.OK("添加成功！");
    }

    /**
     * 编辑
     *
     * @param publicizeDataRecord
     * @return
     */
    @AutoLog(value = "推广数据记录-编辑")
    @ApiOperation(value = "推广数据记录-编辑", notes = "推广数据记录-编辑")
    @RequestMapping(value = "/edit", method = {RequestMethod.PUT, RequestMethod.POST})
    public Result<?> edit(@RequestBody PublicizeDataRecord publicizeDataRecord) {
        publicizeDataRecordService.updateById(publicizeDataRecord);
        return Result.OK("编辑成功!");
    }

    /**
     * 通过id删除
     *
     * @param id
     * @return
     */
    @AutoLog(value = "推广数据记录-通过id删除")
    @ApiOperation(value = "推广数据记录-通过id删除", notes = "推广数据记录-通过id删除")
    @DeleteMapping(value = "/delete")
    public Result<?> delete(@RequestParam(name = "id", required = true) String id) {
        publicizeDataRecordService.removeById(id);
        return Result.OK("删除成功!");
    }

    /**
     * 批量删除
     *
     * @param ids
     * @return
     */
    @AutoLog(value = "推广数据记录-批量删除")
    @ApiOperation(value = "推广数据记录-批量删除", notes = "推广数据记录-批量删除")
    @DeleteMapping(value = "/deleteBatch")
    public Result<?> deleteBatch(@RequestParam(name = "ids", required = true) String ids) {
        this.publicizeDataRecordService.removeByIds(Arrays.asList(ids.split(",")));
        return Result.OK("批量删除成功！");
    }

    /**
     * 通过id查询
     *
     * @param id
     * @return
     */
    @AutoLog(value = "推广数据记录-通过id查询")
    @ApiOperation(value = "推广数据记录-通过id查询", notes = "推广数据记录-通过id查询")
    @GetMapping(value = "/queryById")
    public Result<?> queryById(@RequestParam(name = "id", required = true) String id) {
        PublicizeDataRecord publicizeDataRecord = publicizeDataRecordService.getById(id);
        return Result.OK(publicizeDataRecord);
    }

    /**
     * 导出excel
     *
     * @param request
     * @param publicizeDataRecord
     */
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, PublicizeDataRecord publicizeDataRecord) {
        return super.exportXls(request, publicizeDataRecord, PublicizeDataRecord.class, "推广数据记录");
    }

    /**
     * 通过excel导入数据
     *
     * @param request
     * @param response
     * @return
     */
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, PublicizeDataRecord.class);
    }

}
