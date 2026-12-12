package pl.piotrtrybala.sdk.types;

public enum EmbeddingType {
    TEXT("TEXT"),;

    private final String contentType;

    EmbeddingType(String contentType) {
        this.contentType = contentType;
    }

    public String getContentType() {
        return contentType;
    }
}
