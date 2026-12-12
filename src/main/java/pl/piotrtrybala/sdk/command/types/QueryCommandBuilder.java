package pl.piotrtrybala.sdk.command.types;

import pl.piotrtrybala.sdk.command.CommandBuilder;

public class QueryCommandBuilder implements CommandBuilder {

    private String sessionToken;

    public QueryCommandBuilder() {}

    public QueryCommandBuilder sessionToken(String sessionToken) {
        this.sessionToken = sessionToken;
        return this;
    }

    @Override
    public String build() {
        return "QUERY " + sessionToken + ";";
    }
}
