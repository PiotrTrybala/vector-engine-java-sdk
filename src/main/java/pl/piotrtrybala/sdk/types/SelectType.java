package pl.piotrtrybala.sdk.types;

public enum SelectType {

    METADATA("METADATA"),
    TEXT("TEXT"),;

    private final String type;

    SelectType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}
