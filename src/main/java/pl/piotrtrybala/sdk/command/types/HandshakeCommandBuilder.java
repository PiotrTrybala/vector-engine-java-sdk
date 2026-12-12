package pl.piotrtrybala.sdk.command.types;

import pl.piotrtrybala.sdk.command.CommandBuilder;

public class HandshakeCommandBuilder implements CommandBuilder {
    @Override
    public String build() {
        return "HANDSHAKE;";
    }
}
