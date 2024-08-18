package com.example.springbootaidemo.rag;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DocumentLoader {

    private final TokenTextSplitter textSplitter;

    public DocumentLoader() {
        this.textSplitter = new TokenTextSplitter(
            800,   // defaultChunkSize
            350,   // minChunkSizeChars
            200,   // minChunkLengthToEmbed
            5,     // maxNumChunks
            true   // keepSeparator
        );
    }

    public List<Document> loadAndSplit(Resource resource) {
        TextReader textReader = new TextReader(resource);
        List<Document> documents = textReader.get();
        return textSplitter.apply(documents);
    }

    public List<Document> splitText(String text) {
        Document document = new Document(text);
        return textSplitter.apply(List.of(document));
    }
}
