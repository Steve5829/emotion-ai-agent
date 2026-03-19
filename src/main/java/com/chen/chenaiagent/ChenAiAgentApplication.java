package com.chen.chenaiagent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration; // 👈 引入这个

// 👇 exclude 里加上 DataSourceAutoConfiguration.class
@SpringBootApplication(exclude = {
        org.springframework.ai.autoconfigure.vectorstore.pgvector.PgVectorStoreAutoConfiguration.class,
        DataSourceAutoConfiguration.class
})
public class ChenAiAgentApplication {

    public static void main(String[] args) {
        SpringApplication.run(ChenAiAgentApplication.class, args);
    }
}