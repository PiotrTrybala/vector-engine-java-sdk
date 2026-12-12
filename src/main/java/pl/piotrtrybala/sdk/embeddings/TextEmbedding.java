package pl.piotrtrybala.sdk.embeddings;

public class TextEmbedding implements Embedding {

    private final String text;

    public TextEmbedding(String text) {
        this.text = text;
    }

    @Override
    public String getValue() {
        return text;
    }

    @Override
    public EmbeddingType getType() {
        return EmbeddingType.TEXT;
    }
}
