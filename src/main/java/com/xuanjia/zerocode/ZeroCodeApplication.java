package com.xuanjia.zerocode;

import org.apache.ibatis.annotations.Mapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy(exposeProxy = true)
@MapperScan("com.xuanjia.zerocode.mapper")
public class ZeroCodeApplication {
    public static void main(String[] args) {
        SpringApplication.run(ZeroCodeApplication.class, args);
    }

}
