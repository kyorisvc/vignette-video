package org.jeecg.modules.basics.signin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.jeecg.common.constant.CommonConstant;
import org.jeecg.modules.basics.signin.constant.SignInConstant;
import org.jeecg.modules.basics.signin.entity.SigninGoods;
import org.jeecg.modules.basics.signin.mapper.SigninGoodsMapper;
import org.jeecg.modules.basics.signin.service.ISigninGoodsService;
import org.jeecg.modules.basics.vo.SigninVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Description: 商品设置
 * @Author: jeecg-boot
 * @Date:   2024-08-16
 * @Version: V1.0
 */
@Service
public class SigninGoodsServiceImpl extends ServiceImpl<SigninGoodsMapper, SigninGoods> implements ISigninGoodsService {

    @Resource
    private SigninGoodsMapper mapper;

    @Override
    public List<SigninGoods> signinGoodsList(SigninVo signinVo) {
        String sysOrgCode = signinVo.getSysOrgCode();
        QueryWrapper<SigninGoods> wrapper = new QueryWrapper<>();
        wrapper.eq("sys_org_code", sysOrgCode)
                .eq("goods_state", SignInConstant.SIGNIN_PUBLIC_STATUS_Y)
                .eq("del_flag", CommonConstant.DEL_FLAG_0)
                .ge("goods_quantity", 0);
        return mapper.selectList(wrapper);
    }
}
