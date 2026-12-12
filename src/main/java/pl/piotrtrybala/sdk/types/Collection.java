package pl.piotrtrybala.sdk.types;

import pl.piotrtrybala.sdk.SDK;
import pl.piotrtrybala.sdk.embeddings.Embedding;
import pl.piotrtrybala.sdk.results.types.InsertResult;
import pl.piotrtrybala.sdk.results.types.SelectResult;
import pl.piotrtrybala.sdk.results.types.UpdateResult;

public class Collection {

    private final String collectionName;
    private final SDK client;

    public Collection(SDK client, String name) {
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

    public UpdateResult updateMetadata(Id id, Metadata metadata, String where) throws SDKException {
        return client.updateMetadata(
                collectionName,
                id,
                metadata,
                where
        );
    }

    public UpdateResult updateEmbedding(Id id, Embedding embedding, String where) throws SDKException {
        return client.updateEmbedding(
                collectionName,
                id,
                embedding,
                where
        );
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
