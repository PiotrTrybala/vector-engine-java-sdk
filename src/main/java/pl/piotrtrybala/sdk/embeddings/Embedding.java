package pl.piotrtrybala.sdk.embeddings;

public interface Embedding  {
    Object getValue();
    EmbeddingType getType();
//    private final ContentType type;
//    private final Object value;
//
//    public Embedding(ContentType type, T value) {
//        this.type = type;
//        this.value = value;
//    }
//
//    public ContentType getType() {
//        return type;
//    }
//
//    public T getValue() {
//        return value;
//    }
}
