package pl.piotrtrybala.sdk.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pl.piotrtrybala.sdk.client.results.BaseResult;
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
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(Status.class, new StatusAdapter())
                .registerTypeAdapter(Error.class, new ErrorAdapter())
                .create();

        String handshakeCommand = prepareHandshakeCommand();
        String handshakeResponse = sendCommand(handshakeCommand);
        BaseResult baseHandshakeResponse = gson.fromJson(handshakeResponse, BaseResult.class);
        System.out.println(baseHandshakeResponse);

        String authCommand = prepareAuthCommand(username, password);
        String authResponse = sendCommand(authCommand);
        BaseResult baseAuthResponse = gson.fromJson(authResponse, BaseResult.class);
        System.out.println(baseAuthResponse);

        return false;
    }

    private String prepareHandshakeCommand() {
        return "HANDSHAKE;";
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
        return null;
    }

    @Override
    public Session currentSession() {
        return null;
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
    public void close() throws SDKException {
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
