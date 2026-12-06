package pl.piotrtrybala.sdk.client;

import pl.piotrtrybala.sdk.client.types.SDKException;

import java.util.List;

public interface BaseClient<U, S, C> {

    boolean handshake(String username, String password) throws SDKException;
    boolean open();

    U currentUser();
    S currentSession();
    C currentCollection();


    boolean sendCommand(String command);
    boolean sendBatchCommand(List<String> command);

    void close();
}
