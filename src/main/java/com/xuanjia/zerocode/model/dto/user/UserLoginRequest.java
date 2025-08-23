package com.xuanjia.zerocode.model.dto.user;

import lombok.Data;

import java.io.Serializable;


/**
 * 用户登陆
 */
@Data
public class UserLoginRequest implements Serializable {
    /**
     * ID
     */
    private Long id;

    /**
     * 账号
     */
    private String userAccount;

    /**
     * 密码
     */
    private String userPassword;

    private static final long serialVersionUID = 1L;
}
