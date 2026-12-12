package pl.piotrtrybala.sdk;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pl.piotrtrybala.sdk.embeddings.Embedding;
import pl.piotrtrybala.sdk.results.types.InsertResult;
import pl.piotrtrybala.sdk.results.types.UpdateResult;
import pl.piotrtrybala.sdk.types.*;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.StandardSocketOptions;
import java.nio.channels.SocketChannel;
import java.util.List;

public class BaseClient implements Client {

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

    @Override
    public boolean handshake(String username, String password) throws SDKException {
        return false;
    }

    @Override
    public boolean open() throws SDKException {
        return false;
    }

    @Override
    public String sendCommand(String command) throws SDKException {
        return "";
    }

    @Override
    public List<String> sendBatchCommand(List<String> command) throws SDKException {
        return List.of();
    }

    @Override
    public void close() throws SDKException {

    }

    InsertResult insert(String collectionName, Embedding embedding) throws SDKException {
        return null;
    }

    UpdateResult updateMetadata(String collectionName, Id id, Metadata metadata, String where) throws SDKException {
        return null;
    }

    UpdateResult updateEmbedding(String collectionName, Id id, Embedding embedding, String where) throws SDKException {
        return null;
    }

}
