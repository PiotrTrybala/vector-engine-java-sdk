package pl.piotrtrybala.sdk.command;

import pl.piotrtrybala.sdk.command.types.*;

import java.util.HashMap;

public class CommandBuilderRegistry {
    public static CommandBuilder getBuilder(CommandType type) {
        switch(type) {
            case HANDSHAKE -> {
                return new HandshakeCommandBuilder();
            }
            case AUTH -> {
                return new AuthCommandBuilder();
            }
            case QUERY -> {
                return new QueryCommandBuilder();
            }
            case USE -> {
                return new UseCommandBuilder();
            }
            case INSERT -> {
                return new InsertCommandBuilder();
            }
            case UPDATE -> {
                return new UpdateCommandBuilder();
            }
            case SELECT -> {
                return new SelectCommandBuilder();
            }
            default -> {
                return null;
            }
        }
    }

}
