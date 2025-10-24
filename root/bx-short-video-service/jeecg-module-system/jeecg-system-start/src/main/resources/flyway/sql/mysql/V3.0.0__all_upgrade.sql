-- bx_video.bx_film_video definition
-- 本地剧目资源表
drop table if exists bx_film_video_base;
CREATE TABLE `bx_film_video_base`
(
    `id`                      varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键id',

    `base_video_name`         varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '基础剧目名称',
    `base_video_poster`       varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '基础剧目海报',
    `total`                   INT                                                            DEFAULT 0 COMMENT '总集数',
    `year`                    INT                                                            DEFAULT 0 COMMENT '上市年份',
    `album_status`            char(1)                                                        DEFAULT NULL COMMENT '短剧更新状态：1-未上映，2-更新中，3-已完结(默认都是3)',
    `recommendation`          varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '推荐语(12字以内)',
    `desp`                    varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '简介(200字以内)',
    `director`                varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '导演，多个导演用逗号分割',
    `production_organisation` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '制作商',

    `del_flag`                char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci       DEFAULT NULL COMMENT '删除状态(1-正常,0-已删除)',
    `create_by`               varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   DEFAULT NULL COMMENT '创建人',
    `create_time`             datetime                                                       DEFAULT NULL COMMENT '创建时间',
    `update_by`               varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   DEFAULT NULL COMMENT '更新人',
    `update_time`             datetime                                                       DEFAULT NULL COMMENT '更新时间',
    `tenant_id`               int                                                            DEFAULT NULL COMMENT '租户ID',
    `sys_org_code`            varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   DEFAULT NULL COMMENT '所属部门',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_general_ci
  ROW_FORMAT = dynamic COMMENT ='基础视频剧目主表';

-- 本地剧目演员表
drop table if exists bx_film_video_actor;
CREATE TABLE `bx_film_video_actor`
(
    `id`              varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '主键id',
    `actor_avatar`    varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '演员照片',
    `actor_name`      varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '演员姓名',
    `actor_role`      varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '演员扮演角色',
    `actor_introduce` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '演员介绍',
    `base_film_id`    varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '关联的基础剧目ID',
    `tenant_id`       int                                                           DEFAULT NULL COMMENT '租户ID',
    `del_flag`        tinyint(1) DEFAULT NULL COMMENT '删除状态(0-正常,1-删除)',
    `create_by`       varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '创建人登录名称',
    `create_time`     datetime                                                      DEFAULT NULL COMMENT '创建日期',
    `update_by`       varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '更新人登录名称',
    `update_time`     datetime                                                      DEFAULT NULL COMMENT '更新日期',
    `sys_org_code`    varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '所属部门',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_general_ci
  ROW_FORMAT = DYNAMIC COMMENT ='基础剧目演员表';

-- 本地视频资源表
drop table if exists bx_film_video;
CREATE TABLE `bx_film_video`
(
    `id`           varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键id',

    `video_name`   varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '视频名称',
    `poster`       varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '视频单集海报',
    `link`         varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '视频链接',
    `size`         varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '视频大小',
    `belong_id`    varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '归属剧目',

    `del_flag`     char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci       DEFAULT NULL COMMENT '删除状态(1-正常,0-已删除)',
    `create_by`    varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   DEFAULT NULL COMMENT '创建人',
    `create_time`  datetime                                                       DEFAULT NULL COMMENT '创建时间',
    `update_by`    varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   DEFAULT NULL COMMENT '更新人',
    `update_time`  datetime                                                       DEFAULT NULL COMMENT '更新时间',
    `tenant_id`    int                                                            DEFAULT NULL COMMENT '租户ID',
    `sys_org_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   DEFAULT NULL COMMENT '所属部门',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_general_ci
  ROW_FORMAT = DYNAMIC COMMENT ='视频资源表';

-- 抖音剧目表
drop table if exists bx_douyin_drama;
CREATE TABLE `bx_douyin_drama`
(
    `id`                      varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '主键id',

    `name`                    varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '剧目名称',
    `total`                   INT                                                            DEFAULT 0 COMMENT '总集数',
    `year`                    INT                                                            DEFAULT 0 COMMENT '上市年份',
    `duration`                INT                                                            DEFAULT 0 COMMENT '平均时长',
    `qualification`           INT                                                            DEFAULT 0 COMMENT '[保留字段] 资质状态：1-未报审，2-报审通过，3-报审不通过，4-不建议报审',
    `record_type`             INT                                                            DEFAULT 0 COMMENT '广电备案号类型：10=普通备案号，20=重点备案号',
    `playlet_production_cost` INT                                                            DEFAULT 0 COMMENT '制作成本类型(10=30万以下,20=30~100万,30=100万以上)',
    `poster`                  varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '海报',
    `broadcast_record_number` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '广电备案号',
    `director`                varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '导演，多个导演以逗号分割',
    `producer`                varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '制作人，多个导演以逗号分割',
    `version`                 varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '编辑版本',
    `audit_version`           varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '送审版本',
    `album_status`            char(1)                                                        DEFAULT NULL COMMENT '短剧更新状态：1-未上映，2-更新中，3-已完结(默认都是3)',
    `upload_status`           char(1)                                                        DEFAULT NULL COMMENT '上传状态(0-未上传 1-上传中 2-上传成功 3-上传失败)',
    `audit_status`            char(1)                                                        DEFAULT NULL COMMENT '审核状态(0-未审核 1-审核中 2-审核成功 3-审核失败)',
    `status`                  char(1)                                                        DEFAULT NULL COMMENT '架状态(0-未上架 1-已上架)',
    `err_msg`                 varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '上传或者审核失败原因',
    `recommendation`          varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '推荐语(12字以内)',
    `actor`                   varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '演员，多个以逗号分割',
    `desp`                    varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '简介(200字以内)',
    `tags`                    varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '剧目类目标签，详细查看抖音文档',
    `poster_pic_id`           varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '海报媒资ID',
    `drama_id`                varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '抖音剧目媒资ID',
    `production_organisation` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '制作商',
    `scope`                   varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '审核通过之后具有的能力：播放、投广、挂载',
    `summary`                 varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '内容梗概(1000字以内)',
    `cost_distribution_uri`   varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '成本比例配置，需要使用模板打印然后盖章照片的URL',
    `assurance_uri`           varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '承诺书，同成本比例配置',
    `base_film_id`            varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '关联的剧目基础表ID',

    `drama_mode`              char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci       DEFAULT NULL COMMENT '短剧模式，1-免费模式，2-付费模式',
    `drama_channel`           char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci       DEFAULT NULL COMMENT '短剧频道，1-男生，2-女生',
    `drama_sign`              char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci       DEFAULT NULL COMMENT '短剧标识，1-推荐，2-精选',
    `unlock_mode`             char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci       DEFAULT NULL COMMENT '解锁模式，1-看广告解锁，2-付费解锁',
    `drama_free_start`        int                                                            DEFAULT 1 COMMENT '免费起始剧集数',
    `drama_free_end`          int                                                            DEFAULT 1 COMMENT '免费结束剧集数',
    `unlock_number`           int                                                            DEFAULT 0 COMMENT '解锁剧集数（触发解锁后一次性解锁几集）',

    `del_flag`                char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci       DEFAULT NULL COMMENT '删除状态(1-正常,0-已删除)',
    `create_by`               varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   DEFAULT NULL COMMENT '创建人',
    `create_time`             datetime                                                       DEFAULT NULL COMMENT '创建时间',
    `update_by`               varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   DEFAULT NULL COMMENT '更新人',
    `update_time`             datetime                                                       DEFAULT NULL COMMENT '更新时间',
    `tenant_id`               int                                                            DEFAULT NULL COMMENT '租户ID',
    `sys_org_code`            varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   DEFAULT NULL COMMENT '所属部门',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_general_ci
  ROW_FORMAT = DYNAMIC COMMENT ='抖音剧目表（同步抖音媒资）';

-- 抖音剧目剧集表
drop table if exists bx_douyin_drama_series;
CREATE TABLE `bx_douyin_drama_series`
(
    `id`               varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   NOT NULL COMMENT '主键id',
    `url`              varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '剧集链接',
    `title`            varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '剧集标题',
    `description`      varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '单集描述',
    `format`           varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '格式',
    `local_drama_id`   varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  NOT NULL COMMENT '本地抖音剧目ID',
    `open_video_id`    varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '抖音媒资ID',
    `episode_id`       varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '抖音云播放ID',
    `bind_path`        varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '绑定的路径',
    `bind_path_params` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '绑定的路径参数，格式必须固定为，只能有一个key:val：[{"aaa":111},{"bbb":222}]',
    `upload_status`    char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci       NOT NULL COMMENT '上传状态：0-未上传，1-上传中,2-上传成功,3-上传失败',
    `err_msg`          varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '上传异常信息',
    `tenant_id`        int                                                            DEFAULT NULL COMMENT '租户ID',
    `del_flag`         tinyint(1) DEFAULT NULL COMMENT '删除状态(0-正常,1-删除)',
    `create_by`        varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   DEFAULT NULL COMMENT '创建人登录名称',
    `create_time`      datetime                                                       DEFAULT NULL COMMENT '创建日期',
    `update_by`        varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   DEFAULT NULL COMMENT '更新人登录名称',
    `update_time`      datetime                                                       DEFAULT NULL COMMENT '更新日期',
    `sys_org_code`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci   DEFAULT NULL COMMENT '所属部门',
    `price`            decimal(10, 0)                                                 DEFAULT '0' COMMENT '价格',
    `drama_series`     int                                                            DEFAULT NULL COMMENT '集数序号',
    `play_unreal`      int                                                            DEFAULT '0' COMMENT '虚拟播放数',
    `like_unreal`      int                                                            DEFAULT '0' COMMENT '虚拟点赞数',
    `transmit_unreal`  int                                                            DEFAULT '0' COMMENT '虚拟转发数',
    `collect_unreal`   int                                                            DEFAULT '0' COMMENT '虚拟收藏数',
    `size`             bigint                                                         DEFAULT '0' COMMENT '视频大小',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='抖音剧目剧集表';


-- 轮播管理表
drop table if exists bx_film_carousel;
CREATE TABLE `bx_film_carousel`
(
    `id`            varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键id',

    `title`         varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '标题',
    `base_video_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '基础剧目ID',
    `image`         varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '轮播图片链接',
    `label`         char(1)                                                       DEFAULT NULL COMMENT '标识，1-剧目轮播',
    `location`      char(1)                                                       DEFAULT NULL COMMENT '轮播位置，1-首页轮播',
    `status`        char(1)                                                       DEFAULT NULL COMMENT '轮播状态，1-启用，0-停用',
    `sort`          integer                                                       DEFAULT NULL COMMENT '排序',

    `del_flag`      char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci      DEFAULT NULL COMMENT '删除状态(1-正常,0-已删除)',
    `create_by`     varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '创建人',
    `create_time`   datetime                                                      DEFAULT NULL COMMENT '创建时间',
    `update_by`     varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '更新人',
    `update_time`   datetime                                                      DEFAULT NULL COMMENT '更新时间',
    `tenant_id`     int                                                           DEFAULT NULL COMMENT '租户ID',
    `sys_org_code`  varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci  DEFAULT NULL COMMENT '所属部门',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_general_ci
  ROW_FORMAT = DYNAMIC COMMENT ='轮播管理';

-- 微信剧目表
ALTER TABLE bx_video.bx_film_drama ADD base_film_id varchar(100) NULL COMMENT '本地剧目ID';
ALTER TABLE bx_video.bx_film_drama MODIFY COLUMN drama_describe TEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '短剧介绍';
