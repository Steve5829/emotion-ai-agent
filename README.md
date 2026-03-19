# emotion-ai-agent: Enterprise Intelligent Agent Ecosystem

An enterprise-grade implementation of autonomous AI agents using the **Spring AI** framework. This project features an **AI Emotion Consultant** (utilizing RAG and Tool Calling) and a self-planning autonomous agent capable of complex task execution.

## 🌟 Key Features

### 1. Emotion-AI Consultant (RAG + Context)
* **Multi-turn Conversation:** Built-in persistence-based dialogue memory for natural, context-aware interactions.
* **RAG (Retrieval-Augmented Generation):** Custom knowledge base integration using **PgVector** for domain-specific emotional support.
* **Structured Output:** Generates formatted "Emotional Assessment Reports" using Spring AI’s structured output capabilities.
* **Tool Calling:** Automatically invokes local tools and external APIs to assist users in real-time.

### 2. Autonomous Planning Agent
* **ReAct Logic:** Implements "Reason + Act" loops to decompose complex user requests into executable steps.
* **MCP (Model Context Protocol):** Integrates third-party services via the new industry-standard protocol for extensible AI capabilities.
* **Full-Cycle Workflow:** Capable of web searching, resource gathering, and generating comprehensive PDF documents autonomously.

## 🛠️ Tech Stack

* **Core Framework:** Java 21, Spring Boot 3.4+, **Spring AI**
* **LLM Model:** Qwen (Alibaba Cloud DashScope) / Ollama
* **Vector Database:** **PgVector** (PostgreSQL extension)
* **Communication:** SSE (Server-Sent Events) for real-time streaming
* **Protocols:** MCP (Model Context Protocol)
* **Utilities:** Jsoup (Web Scraping), iText (PDF Generation), Kryo (High-performance Serialization)

## 🏗️ System Architecture

The project follows a modern AI application architecture:
1.  **Ingestion:** ETL pipeline for document chunking and vector embedding.
2.  **Orchestration:** Spring AI ChatClient with custom **Advisors** for memory and RAG logic.
3.  **Interaction:** Real-time feedback via SSE and structured data responses.

## 🚀 Getting Started

### Prerequisites
* JDK 21
* Docker (for PgVector and local LLM services)
* DashScope / OpenAI API Key

### Installation
1. **Clone the repository**
   ```bash
   git clone [https://github.com/Steve5829/emotion-ai-agent.git](https://github.com/Steve5829/emotion-ai-agent.git)
