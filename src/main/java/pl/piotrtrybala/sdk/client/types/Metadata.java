package pl.piotrtrybala.sdk.client.types;

import java.util.HashMap;

public class Metadata {

    private HashMap<String, Object> kv;

    public Metadata add(String key, Object value) {
        kv.put(key, value);
        return this;
    }

    public HashMap<String, Object> build() {
        return kv;
    }

}
