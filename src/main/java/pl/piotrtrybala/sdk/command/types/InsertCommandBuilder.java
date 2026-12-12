package pl.piotrtrybala.sdk.command.types;

import pl.piotrtrybala.sdk.command.CommandBuilder;
import pl.piotrtrybala.sdk.embeddings.EmbeddingType;
import pl.piotrtrybala.sdk.types.SDKException;

import java.nio.charset.StandardCharsets;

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
    public String build() throws SDKException {

        if (collectionName == null) {
            throw new SDKException("missing collectionName parameter");
        }
        if (type == null) {
            throw new SDKException("missing type parameter");
        }

        if (data == null) {
            throw new SDKException("missing data parameter");
        }

        return "INSERT INTO " +
                collectionName +
                " TYPE " +
                type.getEmbeddingType() +
                " BEGIN `" +
                new String(data, StandardCharsets.UTF_8) +
                " ` END;";
    }
}
