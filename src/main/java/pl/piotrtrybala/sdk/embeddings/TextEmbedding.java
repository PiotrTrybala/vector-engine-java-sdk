package pl.piotrtrybala.sdk.embeddings;

import java.nio.charset.StandardCharsets;

public class TextEmbedding implements Embedding {

    private final String text;

    public TextEmbedding(String text) {
        this.text = text;
    }

    @Override
    public byte[] getValue() {
        return StandardCharsets.UTF_8.encode(text).array();
    }

    @Override
    public EmbeddingType getType() {
        return EmbeddingType.TEXT;
    }
}
