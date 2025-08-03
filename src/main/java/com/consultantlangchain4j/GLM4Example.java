package com.consultantlangchain4j;

import dev.langchain4j.http.client.spring.restclient.SpringRestClientBuilderFactory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;


public class GLM4Example {
    public static void main(String[] args) {

        OpenAiChatModel model = OpenAiChatModel.builder()
                .baseUrl("https://open.bigmodel.cn/api/paas/v4/")
                .apiKey(System.getenv("API-KEY")) // 确保环境变量已设置
                .httpClientBuilder(new SpringRestClientBuilderFactory().create())
                .modelName("glm-4-air-250414") // 使用支持的模型名
                .logRequests(true)
                .logResponses(true)
                .build();

        String response = model.chat("你好，请介绍一下你自己。");
        System.out.println("Response: " + response);
    }
}


