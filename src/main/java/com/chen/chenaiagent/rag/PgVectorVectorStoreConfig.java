package com.chen.chenaiagent.rag;

import jakarta.annotation.Resource;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Qualifier; // 👈 记得引入这个包
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class PgVectorVectorStoreConfig {

    @Resource
    private LoveAppDocumentLoader loveAppDocumentLoader;

    @Bean
    // 👇 重点修改：加上 @Qualifier("dashscopeEmbeddingModel")
    // 这样 Spring 就知道要在 DashScope 和 Ollama 之间选谁了
    public VectorStore vectorStore(@Qualifier("dashscopeEmbeddingModel") EmbeddingModel embeddingModel) {

        // 使用内存存储
        SimpleVectorStore simpleVectorStore = SimpleVectorStore.builder(embeddingModel).build();

        // 加载文档
        try {
            List<Document> documents = loveAppDocumentLoader.loadMarkdowns();
            simpleVectorStore.add(documents);
            System.out.println("✅ RAG 启动成功！已加载 " + documents.size() + " 份文档到内存。");
        } catch (Exception e) {
            System.err.println("❌ 文档加载失败：" + e.getMessage());
        }

        return simpleVectorStore;
    }
}