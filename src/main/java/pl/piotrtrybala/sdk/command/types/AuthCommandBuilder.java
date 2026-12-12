package pl.piotrtrybala.sdk.command.types;

import pl.piotrtrybala.sdk.command.CommandBuilder;

public class AuthCommandBuilder implements CommandBuilder {

    private String username;
    private String password;

    public AuthCommandBuilder() {}

    public AuthCommandBuilder username(String username) {
        this.username = username;
        return this;
    }

    public AuthCommandBuilder password(String password) {
        this.password = password;
        return this;
    }

    @Override
    public String build() {
        return "AUTH " + username + " " + password + ";";
    }
}
