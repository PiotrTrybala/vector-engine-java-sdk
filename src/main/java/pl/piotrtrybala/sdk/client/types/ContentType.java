package pl.piotrtrybala.sdk.client.types;

public enum ContentType {
    TEXT("TEXT"),;

    private final String contentType;

    ContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getContentType() {
        return contentType;
    }
}
