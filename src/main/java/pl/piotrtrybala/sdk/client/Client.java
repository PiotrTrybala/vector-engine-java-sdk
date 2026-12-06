package pl.piotrtrybala.sdk.client;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pl.piotrtrybala.sdk.client.types.*;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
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
            context = new Context(socketChannel);
        } catch (IOException e) {
            LOGGER.error("client network error: " + e.getMessage());
        }

    }


    @Override
    public boolean handshake(String username, String password) throws SDKException {

        List<String> commands = new ArrayList<>(List.of(
                prepareHandshakeCommand(),
                prepareAuthCommand(username, password)
        ));



        return false;
    }

    private String prepareHandshakeCommand() {
        return "HANDSHAKE";
    }

    private String prepareAuthCommand(String username, String password) {
        return "AUTH " + username + " " + password + ";";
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
    public boolean sendCommand(String command) {
        return false;
    }

    @Override
    public boolean sendBatchCommand(List<String> command) {
        return false;
    }

    @Override
    public void close() {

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
