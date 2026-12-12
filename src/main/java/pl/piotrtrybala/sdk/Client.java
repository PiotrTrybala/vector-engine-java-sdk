package pl.piotrtrybala.sdk;

import pl.piotrtrybala.sdk.results.InsertResult;
import pl.piotrtrybala.sdk.results.UpdateResult;
import pl.piotrtrybala.sdk.types.*;

import java.io.IOException;
import java.util.List;

public interface Client {
    void start(String host, int port) throws IOException;
    boolean handshake(String username, String password) throws SDKException;
    boolean open() throws SDKException;

    String sendCommand(String command) throws SDKException;
    List<String> sendBatchCommand(List<String> command) throws SDKException;

    void close() throws SDKException;
}
