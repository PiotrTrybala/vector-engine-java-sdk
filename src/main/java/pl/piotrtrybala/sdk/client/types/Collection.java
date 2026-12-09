package pl.piotrtrybala.sdk.client.types;

import pl.piotrtrybala.sdk.client.results.InsertResult;
import pl.piotrtrybala.sdk.client.results.SelectResult;
import pl.piotrtrybala.sdk.client.results.UpdateResult;

public class Collection {

    private String collectionName;

    public Collection(String name) {
        this.collectionName = name;
    }

    public String getCollectionName() {
        return collectionName;
    }

    public void setCollectionName(String collectionName) {
        this.collectionName = collectionName;
    }

    public InsertResult insert(Embedding embedding) {
        return null;
    }

    public UpdateResult update(UpdateType type, UpdateEntity entity, Id id) {
        return null;
    }

    public SelectResult select() {
        return null;
    }



}
