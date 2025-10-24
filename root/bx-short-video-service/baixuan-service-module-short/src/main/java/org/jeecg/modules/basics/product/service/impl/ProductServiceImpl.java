package org.jeecg.modules.basics.product.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.modules.basics.product.entity.Product;
import org.jeecg.modules.basics.product.mapper.ProductMapper;
import org.jeecg.modules.basics.product.service.ProductService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {

    @Resource
    private ProductMapper productMapper;

    @Override
    public void iSave(Product product) {
        this.save(product);
    }
}
