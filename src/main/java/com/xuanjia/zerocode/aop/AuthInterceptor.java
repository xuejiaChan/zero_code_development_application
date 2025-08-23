package com.xuanjia.zerocode.aop;

import com.xuanjia.zerocode.annotation.AuthCheck;
import com.xuanjia.zerocode.exception.BusinessException;
import com.xuanjia.zerocode.exception.ErrorCode;
import com.xuanjia.zerocode.model.entity.User;
import com.xuanjia.zerocode.model.enums.UserRoleEnum;
import com.xuanjia.zerocode.service.UserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

public class AuthInterceptor {

    @Resource
    private UserService userService;
    /**
     * 执行拦截
     * @param joinPoint 切入点
     * @param authCheck 权限校验注解
     * @return
     * @throws Throwable
     */
    @Around("@annotation(authCheck)")
    public Object doInterceptor(ProceedingJoinPoint joinPoint, AuthCheck authCheck) throws Throwable{
        String mustRole = authCheck.mustRole();
        RequestAttributes requestAttributes = RequestContextHolder.currentRequestAttributes();
        HttpServletRequest request = ((ServletRequestAttributes) requestAttributes).getRequest();

        //当前用户
        User loginUser = userService.getLoginUser(request);
        UserRoleEnum mustRoleEunm = UserRoleEnum.getEnumByValue(mustRole);

        //不需要权限，直接放行
        if(mustRoleEunm == null){
            return joinPoint.proceed();
        }


        //必须拥有权限的角色才可以放行
        UserRoleEnum userRoleEnum = UserRoleEnum.getEnumByValue(loginUser.getUserRole());
        if(userRoleEnum == null){
            throw new BusinessException(ErrorCode.NO_AUTH_ERROR,"没有相应的操作权限!");
        }

        if(UserRoleEnum.ADMIN.equals(mustRoleEunm) && !UserRoleEnum.ADMIN.equals(userRoleEnum)){
            throw new BusinessException(ErrorCode.NO_AUTH_ERROR,"没有相应的操作权限!");
        }
        return joinPoint.proceed();
    }
}
