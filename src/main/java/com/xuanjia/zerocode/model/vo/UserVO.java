package com.xuanjia.zerocode.model.vo;

import cn.hutool.core.date.DateTime;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class UserVO implements Serializable {
    /**
     * 用户名称
     */
    private String userAccount;


    /**
     * 用户昵称
     */
    private String userName;

    /**
     * 用户头像
     */
    private String userAvatar;

    /**
     * 用户简介
     */
    private String userProfile;

    /**
     * 用户角色 user / admin
     */
    private String userRole;

    private LocalDateTime localDateTime;

    private static final long serialVersionUID = 1L;

}
