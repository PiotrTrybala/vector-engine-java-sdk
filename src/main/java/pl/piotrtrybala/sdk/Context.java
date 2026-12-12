package pl.piotrtrybala.sdk;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pl.piotrtrybala.sdk.types.Collection;
import pl.piotrtrybala.sdk.types.Session;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Context {

    private static final Logger LOGGER = LogManager.getLogger(Context.class.getName());

    private final SocketChannel channel;
    private final Lock writeLock = new ReentrantLock();
    private final Lock readLock = new ReentrantLock();
    private final Deque<ByteBuffer> writeQueue = new ArrayDeque<>();

    private volatile Session session;
    private volatile Collection collection;

    public Context(SocketChannel channel) {
        this.channel = channel;
    }

    public SocketChannel getChannel() {
        return channel;
    }

    public boolean isAuthenticated() {
        return this.session != null;
    }

    public Session getSession() {
        return session;
    }

    public void setSession(Session session) {
        this.session = session;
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

    public byte[] read() throws IOException {
        readLock.lock();
        try {
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            ByteBuffer buffer = ByteBuffer.allocate(1024);

            int bytesRead;
            while ((bytesRead = channel.read(buffer)) > 0) {
                buffer.flip();
                byte[] chunk = new byte[buffer.remaining()];
                buffer.get(chunk);
                output.write(chunk);
                buffer.clear();
            }

            if (bytesRead == -1 && output.size() == 0) {
                return null;
            }

            return output.toByteArray();
        } finally {
            readLock.unlock();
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
