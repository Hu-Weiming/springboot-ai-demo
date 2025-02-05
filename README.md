# Spring Boot AI Demo

A comprehensive demonstration project showcasing Spring AI integration with Spring Boot, featuring chat completion, embeddings, RAG, streaming, and function calling.

## Features

- **Chat Completion** - Basic and system-prompted conversations with OpenAI
- **Streaming Chat** - Server-Sent Events for real-time streaming responses
- **Embeddings** - Text embedding generation and cosine similarity
- **RAG** - Retrieval Augmented Generation with document ingestion and querying
- **Conversation Memory** - In-memory conversation history management
- **Function Calling** - Tool/function integration (weather example)
- **Prompt Templates** - Reusable prompt templates with variable substitution

## Tech Stack

- Java 17
- Spring Boot 3.2.5
- Spring AI 0.8.1
- OpenAI GPT-4o

## Getting Started

### Prerequisites

- Java 17+
- Maven 3.8+
- OpenAI API key

### Running

```bash
export OPENAI_API_KEY=your-api-key-here
mvn spring-boot:run
```

### Docker

```bash
docker build -t springboot-ai-demo .
docker run -p 8080:8080 -e OPENAI_API_KEY=your-key springboot-ai-demo
```

## API Endpoints

### Chat
```bash
# Basic chat
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"message": "What is Spring AI?"}'

# Chat with system prompt
curl -X POST http://localhost:8080/api/chat/with-system \
  -H "Content-Type: application/json" \
  -d '{"system": "You are a Java expert", "message": "Explain Spring Boot"}'

# Streaming chat
curl http://localhost:8080/api/chat/stream?message=Hello
```

### Embeddings
```bash
# Generate embedding
curl -X POST http://localhost:8080/api/embedding \
  -H "Content-Type: application/json" \
  -d '{"text": "Spring AI is awesome"}'

# Compare similarity
curl -X POST http://localhost:8080/api/embedding/similarity \
  -H "Content-Type: application/json" \
  -d '{"text1": "Hello world", "text2": "Hi there"}'
```

### RAG
```bash
# Ingest document
curl -X POST http://localhost:8080/api/rag/ingest \
  -H "Content-Type: application/json" \
  -d '{"text": "Spring AI provides abstractions for AI models..."}'

# Query with context
curl -X POST http://localhost:8080/api/rag/query \
  -H "Content-Type: application/json" \
  -d '{"question": "What does Spring AI provide?"}'
```

### Health
```bash
curl http://localhost:8080/health
```

## License

MIT
