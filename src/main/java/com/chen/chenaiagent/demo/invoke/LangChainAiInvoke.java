package com.chen.chenaiagent.demo.invoke;

import dev.langchain4j.model.dashscope.QwenChatModel;
import dev.langchain4j.model.chat.ChatLanguageModel;

public class LangChainAiInvoke {
    public static void main(String[] args) {
        // 1. 创建模型实例
        ChatLanguageModel qwenChatModel = QwenChatModel.builder()
                .apiKey("sk-9ec8c43c4dad473e8b1e639bbb4b87dc") // 记得替换为新的 Key
                .modelName("qwen-plus")
                .build();


        String response = qwenChatModel.chat("你好");


        System.out.println(response);
    }
}