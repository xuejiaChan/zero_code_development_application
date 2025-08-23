package com.xuanjia.zerocode.ai;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AiCodeGenerateCodeTest {

    @Resource
    private AICodeGenerateService aiCodeGenerateService;

    @Test
    void getGenerateHtmlService(){
        String result = aiCodeGenerateService.generateHtmlService("xuanjiafightting！");
        Assertions.assertNotNull(result);
    }

    @Test
    void getGenerateMutiplyFileService(){
        String result = aiCodeGenerateService.generateMutiplyFileCodeService("xuanjaifithgting！");
        Assertions.assertNotNull(result);
    }
}