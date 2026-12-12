package pl.piotrtrybala.sdk.command.types;

import pl.piotrtrybala.sdk.command.CommandBuilder;

public class UseCommandBuilder implements CommandBuilder {

    private String collectionName;

    public UseCommandBuilder() {}

    public UseCommandBuilder collectionName(String collectionName) {
        this.collectionName = collectionName;
        return this;
    }

    @Override
    public String build() {
        return "";
    }
}
