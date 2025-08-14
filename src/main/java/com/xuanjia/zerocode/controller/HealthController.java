package com.xuanjia.zerocode.controller;


import com.xuanjia.zerocode.utils.BaseResponse;
import com.xuanjia.zerocode.utils.ResultUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/health")
@Tag(name = "健康检查")
public class HealthController {
    @GetMapping("/")
    @Operation(summary = "健康请求")
    public BaseResponse<String> health(){
        log.info("avx");
        return ResultUtils.success("I'm healthing!");
    }
}
