package com.xuanjia.zerocode.ai;

import dev.langchain4j.service.SystemMessage;

public interface AICodeGenerateService {
    @SystemMessage(fromResource = "123")
    String generateHtmlService(String message);

    @SystemMessage(fromResource = "123")
    String generateMutiplyFileCodeService(String message);
}
