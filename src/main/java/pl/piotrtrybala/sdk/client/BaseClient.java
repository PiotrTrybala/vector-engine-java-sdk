package pl.piotrtrybala.sdk.client;

import pl.piotrtrybala.sdk.client.results.InsertResult;
import pl.piotrtrybala.sdk.client.types.Collection;
import pl.piotrtrybala.sdk.client.types.Embedding;
import pl.piotrtrybala.sdk.client.types.SDKException;

import java.util.List;

public interface BaseClient<U, S, C> {
    boolean handshake(String username, String password) throws SDKException;
    boolean open() throws SDKException;

    U currentUser();
    S currentSession();
    C currentCollection();

    String sendCommand(String command) throws SDKException;
    List<String> sendBatchCommand(List<String> command) throws SDKException;

    Collection collection(String name) throws SDKException;

    InsertResult insert(String collectionName, Embedding embedding) throws SDKException;

    void close() throws SDKException;
}
