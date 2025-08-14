package com.xuanjia.zerocode.exception;

import com.xuanjia.zerocode.utils.BaseResponse;
import com.xuanjia.zerocode.utils.ResultUtils;
import io.swagger.v3.oas.annotations.Hidden;
import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Hidden
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public BaseResponse<?> exceptionHandler(Exception e){
        return ResultUtils.error(ErrorCode.SYSTEM_ERROR,"系统错误！");
    }
}
