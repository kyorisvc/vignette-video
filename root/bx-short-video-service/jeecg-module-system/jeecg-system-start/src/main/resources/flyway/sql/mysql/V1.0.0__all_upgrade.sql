alter table bx_film_drama
    add unlock_free_start varchar(20) null comment '解锁起始剧集';

alter table bx_film_drama
    add unlock_free_end varchar(20) null comment '解锁结束剧集';

alter table bx_allocat_program
    add play_plugin tinyint(1) null comment '播放插件(1.短剧播放器,2.自研播放器)';

alter table bx_allocat_program
    add unlock_state tinyint(1) default 0 null comment '广告解锁剧集(1-启用,0-禁用)';

alter table bx_allocat_program
    add unlock_upper_limit int(10) null comment '解锁上限';

alter table bx_allocat_program
    add login_settings tinyint(1) null comment '登录设置(1.微信登录,2.密码登录,3.验证码登录,4.手机快捷登录)';

alter table bx_film_drama_member
    add account_number varchar(100) null comment '账号';

alter table bx_film_drama_member
    add password varchar(255) null comment '密码';

alter table bx_film_drama_member
    add logon_only varchar(100) null comment '登录唯一标识';

alter table bx_film_drama_member
    add logon_type varchar(100) null comment '登录类型';