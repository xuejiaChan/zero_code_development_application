package com.xuanjia.zerocode.model.dto.user;

import com.xuanjia.zerocode.request.PageRequest;
import lombok.Data;


import java.io.Serializable;

@Data
public class UserQueryRequest extends PageRequest implements Serializable {

    /**
     * 用户 ID
     */
    private Long id;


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

    private static final long serialVersionUID = 1L;
}
