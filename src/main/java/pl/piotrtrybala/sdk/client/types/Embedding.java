package pl.piotrtrybala.sdk.client.types;

public class Embedding implements UpdateEntity {

    private final ContentType type;
    private final Object value;

    public Embedding(ContentType type, String value) {
        this.type = type;
        this.value = value;
    }

    public ContentType getType() {
        return type;
    }

    public Object getValue() {
        return value;
    }
}
