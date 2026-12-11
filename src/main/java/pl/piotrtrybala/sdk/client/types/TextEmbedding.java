package pl.piotrtrybala.sdk.client.types;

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
    public ContentType getType() {
        return ContentType.TEXT;
    }
}
