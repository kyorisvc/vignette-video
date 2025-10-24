package org.jeecg.modules.basics.member.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.basics.member.entity.FilmDramaMember;
import org.jeecg.modules.basics.member.vo.FilmDramaMemberVo;
import org.jeecg.modules.basics.order.vo.OrderRechargeVo;

import java.util.List;

/**
 * @Description: 会员管理表
 * @Author: jeecg-boot
 * @Date: 2024-04-30
 * @Version: V1.0
 */
public interface IFilmDramaMemberService extends IService<FilmDramaMember> {

    List<FilmDramaMember> listFilmDramaMember(FilmDramaMember filmDramaMember);

    void delFilmDramaMemberById(String id);

    void delFilmDramaMemberByIds(List<String> asList);

    //快手授权登录
    FilmDramaMember addMember(Integer tenantId, String sysOrgCode,
                              String openid, String sessionKey, String logonType);

    //账号登录
    FilmDramaMember memberAccountNumberAdd(String sysOrgCode, String accountNumber);

    /**
     * @Title:
     * @author: c_huan
     * @date: 2024/5/15 0015 23:37
     * @Version: 1.0
     * @apiNote: 修改会员状态
     */
    void changeMemberStatus(String id);

    /**
     * @description: 充值成功后编辑会员信息
     * @author hy
     * @date 2024/5/22 15:31
     */
    void editDramaMember(OrderRechargeVo orderRechargeVo);

    Boolean memberOverdueState(String memberId);

    FilmDramaMemberVo filmDramaMember(String memberId);
}
