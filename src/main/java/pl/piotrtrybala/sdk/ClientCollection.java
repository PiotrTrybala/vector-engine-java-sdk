package pl.piotrtrybala.sdk;

public class ClientCollection {

    private String collectionName;

    public ClientCollection(String name) {
        this.collectionName = name;
    }

    public String getCollectionName() {
        return collectionName;
    }

    public void setCollectionName(String collectionName) {
        this.collectionName = collectionName;
    }
}
