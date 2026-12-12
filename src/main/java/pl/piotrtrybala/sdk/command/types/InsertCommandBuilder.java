package pl.piotrtrybala.sdk.command.types;

import pl.piotrtrybala.sdk.command.CommandBuilder;
import pl.piotrtrybala.sdk.types.EmbeddingType;

public class InsertCommandBuilder implements CommandBuilder {

    private String collectionName;
    private EmbeddingType type;
    private byte[] data;

    public InsertCommandBuilder() {}

    public InsertCommandBuilder collectionName(String collectionName) {
        this.collectionName = collectionName;
        return this;
    }

    public InsertCommandBuilder type(EmbeddingType type) {
        this.type = type;
        return this;
    }

    public InsertCommandBuilder data(byte[] data) {
        this.data = data;
        return this;
    }

    @Override
    public String build() {
        return "";
    }
}
