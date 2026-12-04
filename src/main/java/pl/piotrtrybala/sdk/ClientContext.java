package pl.piotrtrybala.sdk;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ClientContext {

    private static final Logger LOGGER = LogManager.getLogger(ClientContext.class.getName());

    private final SocketChannel channel;
    private final Lock writeLock = new ReentrantLock();
    private final Deque<ByteBuffer> writeQueue = new ArrayDeque<>();

    private volatile ClientSession session;
    private volatile ClientCollection collection;

    public ClientContext(SocketChannel channel) {
        this.channel = channel;
    }

    public SocketChannel getChannel() {
        return channel;
    }

    public boolean isAuthenticated() {
        return this.session != null;
    }

    public void write(byte[] data) throws IOException {
        writeLock.lock();
        try {
            ByteBuffer buffer = ByteBuffer.wrap(data);
            while (buffer.hasRemaining()) {
                channel.write(buffer);
            }
        } finally {
            writeLock.unlock();
        }
    }

    public void close() {
        try {
            if (channel != null && channel.isOpen()) {
                channel.close();
            }
        } catch (IOException e) {
            LOGGER.error("failed to close client: {}", e.getMessage());
        }
    }
}
