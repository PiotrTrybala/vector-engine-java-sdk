package pl.piotrtrybala.sdk.client;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pl.piotrtrybala.sdk.client.results.AuthResult;
import pl.piotrtrybala.sdk.client.results.HandshakeResult;
import pl.piotrtrybala.sdk.client.results.QueryResult;
import pl.piotrtrybala.sdk.client.results.UseResult;
import pl.piotrtrybala.sdk.client.types.*;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.StandardSocketOptions;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.util.List;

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
        String handshakeCommand = prepareHandshakeCommand();
        String handshakeResponse = sendCommand(handshakeCommand);
        HandshakeResult handshakeResult = new HandshakeResult().to(handshakeResponse);
        if (handshakeResult.getStatus() != Status.OK) {
            throw new SDKException(handshakeResult.getStatus().getStatus() + ": " + handshakeResult.getError().getMessage());
        }

        String authCommand = prepareAuthCommand(username, password);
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

    private String prepareHandshakeCommand() {
        return "HANDSHAKE;";
    }

    private String prepareQueryCommand(String sessionToken) {
        return "QUERY " + sessionToken + ";";
    }

    private String prepareAuthCommand(String username, String password) {
        return "AUTH " + username + " " + password + ";";
    }

    private byte[] prepareCommandBytes(String command) {
        return command.getBytes(StandardCharsets.UTF_8);
    }

    private byte[] prepareBytes(List<String> commands) {
        StringBuilder builder = new StringBuilder();
        for (String command : commands) {
            builder.append(command);
        }
        return builder.toString().getBytes(StandardCharsets.UTF_8);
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

        String queryCommand = prepareQueryCommand(this.context.getSession().getSessionToken());
        String queryCommandResult = sendCommand(queryCommand);
        QueryResult queryResult = new QueryResult().to(queryCommandResult);
        if (queryResult.getStatus() != Status.OK) {
            throw new SDKException(queryResult.getStatus().getStatus() + ": " + queryResult.getError().getMessage());
        }

        String useCommand = prepareUseCommand(name);
        String useCommandResult = sendCommand(useCommand);
        UseResult useResult = new UseResult().to(useCommandResult);
        if (useResult.getStatus() != Status.OK) {
            throw new SDKException(useResult.getStatus().getStatus() + ": " + useResult.getError().getMessage());
        }


        return null;
    }

    private String prepareUseCommand(String collectionName) {
        return "USE " + collectionName + ";";
    }

    @Override
    public void close() throws SDKException {
        if (this.context == null) {
            throw new SDKException("failed to close client connection.");
        }
        this.context.close();
    }


//
//    private Context context;
//
//    private final int port;
//    private final String host;
//
//    public Client(int port, String host) {
//        this.port = port;
//        this.host = host;
//
//        this.start();
//    }
//
//    @Override
//    public void start() {
//        try {
//            SocketChannel socketChannel = SocketChannel.open(new InetSocketAddress(
//                    this.host,
//                    this.port
//            ));
//            context = new Context(socketChannel);
//        } catch (IOException e) {
//            LOGGER.error("client network error: " + e.getMessage());
//        }
//    }
//
//    @Override
//    public boolean handshake(String username, String password) {
//
//
//
//        return true;
//    }
//
//    @Override
//    public boolean open() {
//        return false;
//    }
//
//    @Override
//    public User currentUser() {
//        return null;
//    }
//
//    @Override
//    public void send(String command) {
//
//    }
//
//    public Context getContext() {
//        return context;
//    }
}
