package org.jeecg.modules.wxApi.film.vo;

import lombok.Data;
import org.jeecg.modules.wxApi.film.entity.FilmDramaSeries;

import java.util.Date;
import java.util.List;

@Data
public class FilmDramaPage {
	
	/**主键id*/
	private String id;
	/**剧目名称*/
	private String dramaName;
	/**剧目id*/
	private String dramaId;
	/**制作方名称*/
	private String producerName;
	/**制作方id*/
	private String producerId;
	/**总集数*/
	private String totalEpisodes;
	/**剧目资质*/
	private String dramaCredential;
	/**发行许可*/
	private String issuanceLicense;
	/**剧目海报*/
	private String dramaPoster;
	/**授权材料*/
	private String licenseMaterial;
	/**短剧模式(0-免费模式,1-付费模式)*/
	private Integer dramaMode;
	/**所属频道(0-男生,1-女生)*/
	private String channel;
	/**短剧标志(0-推荐,1-精选)*/
	private String dramaSign;
	/**地区分类*/
	private Integer regionClassify;
	/**短剧分类 储存选择短剧分类的id*/
	private String dramaClassify;
	/**所属年份*/
	private String dramaYear;
	/**上线时间*/
	private Date onlineTime;
	/**免费起始剧集*/
	private String dramaFreeStart;
	/**免费结束剧集*/
	private String dramaFreeEnd;
	/**解锁模式(0-广告解锁,1-付费解锁)*/
	private String unlockMode;
	/**解锁集数*/
	private Integer unlockNumber;
	/**短剧状态（0-上架,1-下架)*/
	private Integer dramaStatus;
	/**短剧介绍*/
	private Object dramaDescribe;
	/**剧集管理*/
	private List<FilmDramaSeries> filmDramaSeriesList;
	/**审核状态(0-通过,1-拒绝)*/
	private Integer auditingStatus;
	
}
