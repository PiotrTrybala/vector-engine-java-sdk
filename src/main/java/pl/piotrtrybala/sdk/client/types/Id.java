package pl.piotrtrybala.sdk.client.types;

public class Id {
    private final IdType type;
    private final Object value;

    public Id(IdType type, Object value) {
        this.type = type;
        this.value = value;
    }

    public IdType getType() {
        return type;
    }

    public Object getValue() {
        return value;
    }
}
