package org.jeecg.modules.basics.product.controller;

import cn.hutool.core.bean.BeanUtil;
import org.jeecg.common.api.vo.Result;
import org.jeecg.modules.basics.product.entity.Product;
import org.jeecg.modules.basics.product.service.ProductService;
import org.jeecg.modules.basics.product.vo.ProductVo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

@RestController
@RequestMapping("product")
public class ProductController {

    @Resource
    private ProductService productService;

    @PostMapping
    public Result<?> addNew(@RequestBody @Valid ProductVo vo){
        Product product = BeanUtil.copyProperties(vo, Product.class);
        productService.iSave(product);
        return Result.ok();
    }
}
