package com.example.springbootaidemo.rag;

import org.springframework.ai.chat.ChatClient;
import org.springframework.ai.chat.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class RagService {

    private final VectorStore vectorStore;
    private final ChatClient chatClient;
    private final DocumentLoader documentLoader;

    public RagService(VectorStore vectorStore, ChatClient chatClient, DocumentLoader documentLoader) {
        this.vectorStore = vectorStore;
        this.chatClient = chatClient;
        this.documentLoader = documentLoader;
    }

    public void ingestText(String text) {
        List<Document> documents = documentLoader.splitText(text);
        vectorStore.add(documents);
    }

    public String query(String question) {
        List<Document> relevantDocs = vectorStore.similaritySearch(
            SearchRequest.query(question).withTopK(3)
        );

        String context = relevantDocs.stream()
                .map(Document::getContent)
                .collect(Collectors.joining("\n\n"));

        String promptText = """
            Answer the following question based on the provided context.
            If the context doesn't contain relevant information, say so.
            
            Context:
            {context}
            
            Question: {question}
            
            Answer:
            """;

        PromptTemplate template = new PromptTemplate(promptText);
        Prompt prompt = template.create(Map.of(
            "context", context,
            "question", question
        ));

        ChatResponse response = chatClient.call(prompt);
        return response.getResult().getOutput().getContent();
    }
}
