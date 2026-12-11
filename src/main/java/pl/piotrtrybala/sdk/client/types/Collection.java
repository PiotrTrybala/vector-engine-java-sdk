package pl.piotrtrybala.sdk.client.types;

import pl.piotrtrybala.sdk.client.BaseClient;
import pl.piotrtrybala.sdk.client.Client;
import pl.piotrtrybala.sdk.client.results.InsertResult;
import pl.piotrtrybala.sdk.client.results.SelectResult;
import pl.piotrtrybala.sdk.client.results.UpdateResult;

import java.util.HashMap;

public class Collection {

    private final String collectionName;
    private final Client client;

    public Collection(Client client, String name) {
        this.client = client;
        this.collectionName = name;
    }

    public String getCollectionName() {
        return collectionName;
    }

    public InsertResult insert(Embedding embedding) throws SDKException {
        return client.insert(
                collectionName,
                embedding
        );
    }

    public UpdateResult updateMetadata(Id id, HashMap<String, Object> metadata) {
        return null;
    }

    public UpdateResult updateEmbedding(Id id, Embedding embedding) {
        return null;
    }

    public SelectResult selectAll() {
        return null;
    }

    public SelectResult selectText() {
        return null;
    }

    public SelectResult selectMetadata() {
        return null;
    }




}
