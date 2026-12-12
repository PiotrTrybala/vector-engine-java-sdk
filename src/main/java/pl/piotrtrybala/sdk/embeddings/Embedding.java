package pl.piotrtrybala.sdk.embeddings;

public interface Embedding  {
    EmbeddingType getType();
    byte[] getValue();
}
