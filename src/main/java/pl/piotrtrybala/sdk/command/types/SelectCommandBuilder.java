package pl.piotrtrybala.sdk.command.types;

import pl.piotrtrybala.sdk.command.CommandBuilder;
import pl.piotrtrybala.sdk.types.Id;
import pl.piotrtrybala.sdk.types.SDKException;
import pl.piotrtrybala.sdk.types.SelectType;

import java.util.Arrays;
import java.util.List;

public class SelectCommandBuilder implements CommandBuilder {

    private SelectType type;
    private String collectionName;

    private List<String> metadata;

    private Id id;
    private String where = null;

    private int limit = -1;

    private int offset =  -1;

    public SelectCommandBuilder type(SelectType type) {
        this.type = type;
        return this;
    }

    public SelectCommandBuilder collectionName(String collectionName) {
        this.collectionName = collectionName;
        return this;
    }

    public SelectCommandBuilder metadata(List<String> metadata) {
        this.metadata = metadata;
        return this;
    }

    public SelectCommandBuilder id(Id id) {
        this.id = id;
        return this;
    }

    public SelectCommandBuilder where(String where) {
        this.where = where;
        return this;
    }

    public SelectCommandBuilder limit(int limit) {
        this.limit = limit;
        return this;
    }

    public SelectCommandBuilder offset(int offset) {
        this.offset = offset;
        return this;
    }

    @Override
    public String build() throws SDKException {
        String prefix = "SELECT ";
        if (type == SelectType.METADATA) {
            prefix += "METADATA " + Arrays.toString(metadata.toArray());
        } else if (type == SelectType.TEXT) {
            prefix += "TEXT ";
        }

        if (collectionName == null) {
            throw new SDKException("missing collectionName parameter");
        }

        prefix += "FROM " + collectionName;

        prefix += " WHERE " + id.toString();

        if (where != null) {
            prefix += " AND " + where;
        }

        if (limit != -1) {
            prefix += " LIMIT " + limit;
        }

        if (offset != -1) {
            prefix += " OFFSET " + offset;
        }
        prefix += ";";
        return prefix;
    }
}
