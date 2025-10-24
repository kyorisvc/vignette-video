ALTER TABLE `bx_publicize_task`
ADD COLUMN `drama_describe` tinytext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '剧目介绍' AFTER `sys_org_code`,
ADD COLUMN `owning_platform` bigint(1) NULL COMMENT '所属平台(1.微信,2.快手,3.抖音,4.H5/APP)' AFTER `drama_describe`;