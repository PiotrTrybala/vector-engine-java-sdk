package pl.piotrtrybala.sdk;

import java.io.IOException;

public class SDK {

    private static Client client;

    public static void init(String host, int port) {
        if (client != null) {
            throw new IllegalStateException("client is already initialized");
        }
        try {
            client = new ClientImpl();
            client.start(host, port);
        } catch(IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static BaseClient getClient() {
        if (client == null) {
            throw new IllegalStateException("client is not initialized");
        }
        return (BaseClient) client;
    }
}
