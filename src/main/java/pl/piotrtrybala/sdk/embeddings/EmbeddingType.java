package pl.piotrtrybala.sdk.embeddings;

public enum EmbeddingType {
    TEXT("TEXT"),;

    private final String embeddingType;

    EmbeddingType(String embeddingType) {
        this.embeddingType = embeddingType;
    }

    public String getEmbeddingType() {
        return embeddingType;
    }
}
