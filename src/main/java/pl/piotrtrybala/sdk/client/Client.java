package pl.piotrtrybala.sdk.client;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pl.piotrtrybala.sdk.client.command.CommandFactory;
import pl.piotrtrybala.sdk.client.command.CommandType;
import pl.piotrtrybala.sdk.client.results.*;
import pl.piotrtrybala.sdk.client.types.*;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.StandardSocketOptions;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Client implements BaseClient<User, Session, Collection> {

    private static final Logger LOGGER = LogManager.getLogger(Client.class.getName());

    private Context context;

    public Client(String host, int port) {
        this.start(host, port);
    }

    private void start(String host, int port) {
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

    @Override
    public boolean handshake(String username, String password) throws SDKException {
        String handshakeCommand = CommandFactory.prepareCommand(CommandType.HANDSHAKE, new HashMap<>());
        String handshakeResponse = sendCommand(handshakeCommand);
        HandshakeResult handshakeResult = new HandshakeResult().to(handshakeResponse);
        if (handshakeResult.getStatus() != Status.OK) {
            throw new SDKException(handshakeResult.getStatus().getStatus() + ": " + handshakeResult.getError().getMessage());
        }

        String authCommand = CommandFactory.prepareCommand(CommandType.AUTH, new HashMap<>(Map.of("username", username, "password", password)));
        String authResponse = sendCommand(authCommand);
        AuthResult authResult = new AuthResult().to(authResponse);
        if (authResult.getStatus() != Status.OK) {
            throw new SDKException(authResult.getStatus().getStatus() + ": " + handshakeResult.getError().getMessage());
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

    private byte[] prepareCommandBytes(String command) {
        return command.getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public boolean open() {
        return context.getChannel().isOpen();
    }

    @Override
    public User currentUser() {
        return this.context.getSession().getUser();
    }

    @Override
    public Session currentSession() {
        return this.context.getSession();
    }

    @Override
    public Collection currentCollection() {
        return null;
    }

    @Override
    public String sendCommand(String command) throws SDKException {

        byte[] commandBytes = prepareCommandBytes(command);

        try {
            context.write(commandBytes);

            ByteBuffer buffer = ByteBuffer.allocate(32000);
            this.context.getChannel().read(buffer);

            return new String(buffer.array(), StandardCharsets.UTF_8).trim();
        } catch(IOException e) {
            throw new SDKException("failed to send command: " + e.getMessage());
        }
    }

    @Override
    public List<String> sendBatchCommand(List<String> command) throws SDKException {
        return List.of();
    }

    @Override
    public Collection collection(String name) throws SDKException {
        if (!this.context.isAuthenticated()) {
            throw new SDKException("client is not authenticated");
        }

        this.query();
        String useCommand = CommandFactory.prepareCommand(CommandType.USE, new HashMap<>(Map.of("collectionName", name)));
        String useCommandResult = sendCommand(useCommand);
        UseResult useResult = new UseResult().to(useCommandResult);
        if (useResult.getStatus() != Status.OK) {
            throw new SDKException(useResult.getStatus().getStatus() + ": " + useResult.getError().getMessage());
        }

        return new Collection(this, name);
    }

    @Override
    public InsertResult insert(String collectionName, Embedding embedding) throws SDKException {
        this.query();

        String insertCommand = CommandFactory.prepareCommand(CommandType.INSERT, new HashMap<>(Map.of(
                "collectionName", collectionName,
                "contentType", embedding.getType().toString(),
                "content", embedding.getValue()
        )));
        String insertCommandResponse = sendCommand(insertCommand);

        InsertResult result = new InsertResult().to(insertCommandResponse);
        if (result.error()) {
            throw new SDKException(result.getStatus().getStatus() + ": " + result.getError().getMessage());
        }


        return result;
    }

    private void query() throws SDKException {
        String queryCommand = CommandFactory.prepareCommand(CommandType.QUERY, new HashMap<>(Map.of("sessionToken", this.context.getSession().getSessionToken())));
        String queryCommandResult = sendCommand(queryCommand);
        QueryResult queryResult = new QueryResult().to(queryCommandResult);
        if (queryResult.getStatus() != Status.OK) {
            throw new SDKException(queryResult.getStatus().getStatus() + ": " + queryResult.getError().getMessage());
        }
    }

    @Override
    public void close() throws SDKException {
        if (this.context == null) {
            throw new SDKException("failed to close client connection.");
        }
        this.context.close();
    }
}
