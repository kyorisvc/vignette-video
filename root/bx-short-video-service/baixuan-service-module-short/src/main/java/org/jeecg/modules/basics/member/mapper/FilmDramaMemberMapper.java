package org.jeecg.modules.basics.member.mapper;

import java.util.List;

import org.jeecg.modules.basics.member.entity.FilmDramaMember;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.jeecg.modules.basics.member.vo.FilmDramaMemberVo;

/**
 * @Description: 会员管理表
 * @Author: jeecg-boot
 * @Date:   2024-04-30
 * @Version: V1.0
 */
public interface FilmDramaMemberMapper extends BaseMapper<FilmDramaMember> {

    List<FilmDramaMember> listFilmDramaMember(FilmDramaMember filmDramaMember);

    void delFilmDramaMemberById(String id);

    void delFilmDramaMemberByIds(List<String> asList);

    FilmDramaMember memberByWeixinOpenid(String weixinOpenid);

    FilmDramaMemberVo selectFilmDramaMemberVo(FilmDramaMemberVo filmDramaMemberVo);
}
