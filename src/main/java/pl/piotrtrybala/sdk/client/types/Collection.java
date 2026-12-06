package pl.piotrtrybala.sdk.client.types;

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
}
