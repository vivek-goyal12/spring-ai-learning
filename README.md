# Spring AI Learning Project

A hands-on Spring Boot project to learn **Spring AI** step by step. Each lesson maps to a service, controller, and REST endpoint.

**Location:** `/home/vivek/Documents/Projects/spring-ai-learning`

## Prerequisites

- Java 17+
- Maven 3.8+
- **Option A (recommended for learning):** [Ollama](https://ollama.com) — free, runs models locally
- **Option B:** OpenAI API key

## Quick Start (Ollama — free)

```bash
# 1. Install Ollama and pull models
ollama pull llama3.2
ollama pull nomic-embed-text

# 2. Run the app
cd /home/vivek/Documents/Projects/spring-ai-learning
mvn spring-boot:run

# 3. Open the learning guide
curl http://localhost:8080/

# 4. Try your first chat
curl "http://localhost:8080/api/chat?message=What+is+Spring+AI"
```

## Quick Start (OpenAI)

```bash
export OPENAI_API_KEY=sk-your-key-here
mvn spring-boot:run -Popenai -Dspring-boot.run.profiles=openai
```

## Learning Path

| Lesson | Concept | Key Class | Try It |
|--------|---------|-----------|--------|
| 1 | Basic chat | `ChatClient` | `GET /api/chat?message=...` |
| 2 | System prompts | `.system()` | `POST /api/chat/role` |
| 3 | Conversation history | message params | `POST /api/chat/history` |
| 4 | Prompt templates | `PromptTemplate` | `POST /api/prompts/study-buddy` |
| 5 | Embeddings | `EmbeddingModel` | `POST /api/embeddings/similarity` |

## Example Requests

### Lesson 1 — Simple chat
```bash
curl "http://localhost:8080/api/chat?message=Explain+dependency+injection+in+Spring"
```

### Lesson 2 — Custom role (system prompt)
```bash
curl -X POST http://localhost:8080/api/chat/role \
  -H "Content-Type: application/json" \
  -d '{"role":"patient Java tutor","message":"What is a Bean?"}'
```

### Lesson 3 — With history
```bash
curl -X POST http://localhost:8080/api/chat/history \
  -H "Content-Type: application/json" \
  -d '{"history":"User: What is Spring?\nAssistant: Spring is a Java framework.","message":"What is Spring Boot then?"}'
```

### Lesson 4 — Prompt template from file
```bash
curl -X POST http://localhost:8080/api/prompts/study-buddy \
  -H "Content-Type: application/json" \
  -d '{"topic":"ChatClient","question":"How do I chain multiple prompts?"}'
```

### Lesson 5 — Text similarity (embeddings)
```bash
curl -X POST http://localhost:8080/api/embeddings/similarity \
  -H "Content-Type: application/json" \
  -d '{"text1":"Spring Boot REST API","text2":"Building web services with Spring"}'
```

## Project Structure

```
src/main/java/com/learning/springai/
├── SpringAiLearningApplication.java   # Entry point
├── config/AiConfig.java               # ChatClient bean setup
├── controller/                        # REST APIs (one per lesson group)
├── service/                           # Spring AI logic — start reading here
src/main/resources/
├── application.yml                    # Ollama & OpenAI profiles
└── prompts/study-buddy.st             # External prompt template
```

## What to Explore Next

Once you're comfortable with the basics:

1. **Structured output** — map AI responses to Java records with `.entity(MyRecord.class)`
2. **Function calling** — let the model invoke your `@Bean` functions
3. **RAG** — add a vector store (`spring-ai-starter-vector-store-simple`) and retrieve docs before answering
4. **Streaming** — use `.stream()` instead of `.call()` for token-by-token responses

## Docs

- [Spring AI Reference](https://docs.spring.io/spring-ai/reference/)
- [ChatClient API](https://docs.spring.io/spring-ai/reference/api/chatclient.html)
- [Prompt Templates](https://docs.spring.io/spring-ai/reference/api/prompt.html)
