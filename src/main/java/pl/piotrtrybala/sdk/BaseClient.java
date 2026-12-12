package pl.piotrtrybala.sdk;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.tools.picocli.CommandLine;
import pl.piotrtrybala.sdk.command.CommandBuilderRegistry;
import pl.piotrtrybala.sdk.command.CommandType;
import pl.piotrtrybala.sdk.command.types.*;
import pl.piotrtrybala.sdk.embeddings.Embedding;
import pl.piotrtrybala.sdk.results.Result;
import pl.piotrtrybala.sdk.results.types.*;
import pl.piotrtrybala.sdk.types.*;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.StandardSocketOptions;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;

public class BaseClient implements Client {

    private static final int DEFAULT_SELECT_OFFSET = 0;
    private static final int DEFAULT_SELECT_LIMIT = 5;

    private static final Logger LOGGER = LogManager.getLogger(BaseClient.class);

    private Context context;

    public User currentUser() {
        return null;
    }

    public Session currentSession() {
        return null;
    }

    public Collection currentCollection() {
        return null;
    }

    @Override
    public void start(String host, int port) throws IOException {
        try {
            SocketChannel socketChannel = SocketChannel.open(new InetSocketAddress(
                    host,
                    port
            ));
            socketChannel.setOption(StandardSocketOptions.SO_KEEPALIVE, true);
            context = new Context(socketChannel);
        } catch (IOException e) {
            LOGGER.error("client network error: " + e.getMessage());
        }
    }

    private Result dispatch(CommandType type, String command) throws SDKException {
        String raw = this.sendCommand(command);

        if (type == CommandType.HANDSHAKE) {
            return new HandshakeResult().to(raw);
        } else if (type == CommandType.AUTH) {
            return new AuthResult().to(raw);
        } else if (type == CommandType.QUERY) {
            return new QueryResult().to(raw);
        } else if (type == CommandType.USE) {
            return new UseResult().to(raw);
        } else if (type == CommandType.INSERT) {
            return new InsertResult().to(raw);
        } else if (type == CommandType.UPDATE) {
            return new UpdateResult().to(raw);
        }
        return new SelectResult().to(raw);
    }

    @Override
    public boolean handshake(String username, String password) throws SDKException {

        String handshakeCommand = Objects.requireNonNull(CommandBuilderRegistry.getBuilder(CommandType.HANDSHAKE)).build();
        HandshakeResult result = (HandshakeResult) this.dispatch(CommandType.HANDSHAKE, handshakeCommand);

        if (result.error()) {
            throw new SDKException("failed to initialize handshake");
        }

        String authCommand = Objects.requireNonNull((AuthCommandBuilder) CommandBuilderRegistry.getBuilder(CommandType.AUTH))
                .username(username)
                .password(password)
                .build();
        AuthResult authResult = (AuthResult) this.dispatch(CommandType.AUTH, authCommand);
        if (authResult.error()) {
            throw new SDKException("failed to authenticate: " + authResult.getError().getMessage());
        }

        this.context.setSession(new Session(
                new User(
                        authResult.getUserId(),
                        authResult.getUsername()
                ),
                authResult.getSessionToken()
        ));

        return true;
    }

    @Override
    public boolean open() {
        return context.getChannel().isOpen();
    }

    private byte[] prepareCommandBytes(String command) {
        return command.getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public String sendCommand(String command) throws SDKException {
        byte[] commandBytes = prepareCommandBytes(command);

        try {
            context.write(commandBytes);

            ByteBuffer buffer = ByteBuffer.allocate(32000);
            this.context.getChannel().read(buffer);

            return new String(buffer.array(), StandardCharsets.UTF_8).trim();
        } catch (IOException e) {
            throw new SDKException("failed to send command: " + e.getMessage());
        }
    }

    @Override
    public List<String> sendBatchCommand(List<String> command) throws SDKException {
        throw new SDKException("not implemented");
    }

    @Override
    public void close() throws SDKException {
        if (this.context == null) {
            throw new SDKException("failed to close client connection");
        }
        this.context.close();
    }

    private void dispatchQueryCommand() throws SDKException {
        String queryCommand = Objects.requireNonNull((QueryCommandBuilder) CommandBuilderRegistry.getBuilder(CommandType.QUERY))
                .sessionToken(this.context.getSession().getSessionToken())
                .build();
        QueryResult result = (QueryResult) this.dispatch(CommandType.QUERY, queryCommand);
        if (result.error()) {
            throw new SDKException("failed to query database: " + result.getError().getMessage());
        }
    }

    public InsertResult insert(String collectionName, Embedding embedding) throws SDKException {
        this.dispatchQueryCommand();

        String insertCommand = Objects.requireNonNull(
                        (InsertCommandBuilder) CommandBuilderRegistry.getBuilder(CommandType.INSERT)
                ).collectionName(collectionName)
                .type(embedding.getType())
                .data(embedding.getValue())
                .build();
        InsertResult result = (InsertResult) this.dispatch(CommandType.INSERT, insertCommand);
        if (result.error()) {
            throw new SDKException("failed to insert into database: " + result.getError().getMessage());
        }
        return result;
    }

    public UpdateResult updateMetadata(String collectionName, Id id, Metadata metadata, String where) throws SDKException {
        String updateCommand = Objects.requireNonNull(
                        (UpdateCommandBuilder) CommandBuilderRegistry.getBuilder(CommandType.UPDATE)
                ).collectionName(collectionName)
                .id(id)
                .type(UpdateType.METADATA)
                .metadata(metadata)
                .where(where)
                .build();
        UpdateResult result = (UpdateResult) this.dispatch(CommandType.UPDATE, updateCommand);
        if (result.error()) {
            throw new SDKException("failed to update: " + result.getError().getMessage());
        }
        return result;
    }

    public UpdateResult updateEmbedding(String collectionName, Id id, Embedding embedding, String where) throws SDKException {
        String updateCommand = Objects.requireNonNull(
                        (UpdateCommandBuilder) CommandBuilderRegistry.getBuilder(CommandType.UPDATE)
                ).collectionName(collectionName)
                .id(id)
                .type(UpdateType.EMBEDDING)
                .data(embedding.getValue())
                .where(where)
                .build();
        UpdateResult result = (UpdateResult) this.dispatch(CommandType.UPDATE, updateCommand);
        if (result.error()) {
            throw new SDKException("failed to update: " + result.getError().getMessage());
        }
        return result;
    }

    public SelectResult selectMetadata() throws SDKException {
        return null;
    }

    public SelectResult selectText(String collectionName, Id id, int limit, int offset) throws SDKException {

        String selectCommand = Objects.requireNonNull((SelectCommandBuilder) CommandBuilderRegistry.getBuilder(CommandType.SELECT))
                .collectionName(collectionName)
                .id(id)
                .type(SelectType.TEXT)
                .limit(limit)
                .offset(offset)
                .build();
        SelectResult result = (SelectResult) this.dispatch(CommandType.SELECT, selectCommand);
        if (result.error()) {
            throw new SDKException("failed to select: " + result.getError().getMessage());
        }
        return result;
    }

    public SelectResult selectText(String collectionName, Id id) throws SDKException {
        return this.selectText(collectionName, id, DEFAULT_SELECT_LIMIT, DEFAULT_SELECT_OFFSET);
    }

}
