create table if not exists user(
    id bigInt auto_increment primary key comment "主键ID",
    user_account varchar(256) not null  comment "用户名称",
    user_password varchar(512) not null comment "用户密码",
    user_name varchar(256) not null comment "用户昵称",
    user_avatar varchar(1024)  comment "用户头像",
    user_profile varchar(1024)  comment "用户简介",
    user_role varchar(20) default 'user' not null comment "用户角色 user / admin",
    create_time datetime default CURRENT_TIMESTAMP not null comment "创建时间",
    update_time datetime  default CURRENT_TIMESTAMP not null comment "更新时间",
    edit_time datetime  default CURRENT_TIMESTAMP not null comment "编辑时间",
    is_delete BOOLEAN default 0 not null comment "是/否删除  1/ 0",
    UNIQUE KEY uk_user_account(user_account),
    INDEX idx_user_name(user_name)
) comment "用户表"