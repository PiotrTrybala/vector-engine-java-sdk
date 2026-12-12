package pl.piotrtrybala.sdk.command.types;

import pl.piotrtrybala.sdk.command.CommandBuilder;
import pl.piotrtrybala.sdk.types.Id;
import pl.piotrtrybala.sdk.types.Metadata;
import pl.piotrtrybala.sdk.types.SDKException;
import pl.piotrtrybala.sdk.types.UpdateType;

import java.nio.charset.StandardCharsets;

public class UpdateCommandBuilder implements CommandBuilder {

    private UpdateType type;
    private String collectionName;
    private Metadata metadata;
    private byte[] data;
    private Id id;

    private String where = null;

    public UpdateCommandBuilder() {}

    public UpdateCommandBuilder type(UpdateType type) {
        this.type = type;
        return this;
    }

    public UpdateCommandBuilder collectionName(String collectionName) {
        this.collectionName = collectionName;
        return this;
    }

    public UpdateCommandBuilder metadata(Metadata metadata) {
        this.metadata = metadata;
        return this;
    }

    public UpdateCommandBuilder data(byte[] data) {
        this.data = data;
        return this;
    }

    public UpdateCommandBuilder id(Id id) {
        this.id = id;
        return this;
    }

    public UpdateCommandBuilder where(String where) {
        this.where = where;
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

        String prefix = "UPDATE " + collectionName + " TYPE " + type.toString() + " VALUE ";

        if (type == UpdateType.METADATA) {

            if (metadata == null) {
                throw new SDKException("missing metadata parameter");
            }

            prefix += metadata.build();

        } else {
            if (data == null) {
                throw new SDKException("missing data parameter");
            }

            prefix += new String(data, StandardCharsets.UTF_8);
        }
        prefix += " ";
        if (id == null) {
            throw new SDKException("missing id parameter");
        }
        prefix += " WHERE " + id.toString();
        if (where != null) {
            prefix += " " + where + ";";
        }
        return prefix;
    }
}
