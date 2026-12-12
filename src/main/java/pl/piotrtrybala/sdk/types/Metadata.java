package pl.piotrtrybala.sdk.types;

import java.util.HashMap;
import java.util.stream.Collectors;

public class Metadata {

    private HashMap<String, Object> kv;

    private Metadata() {
        this.kv = new HashMap<>();
    }

    public static Metadata newMetadata() {
        return new Metadata();
    }

    public Metadata add(String key, Object value) {
        kv.put(key, value);
        return this;
    }

    public String build() {

        if (kv.isEmpty()) {
            return "[]";
        }

        String body = kv.entrySet().stream()
                .map(entry -> format(entry.getKey(), entry.getValue()))
                .collect(Collectors.joining(","));

        return "[" + body + "]";
    }

    private String format(String key, Object value) {

        String typeName;
        String formattedValue;

        if (value instanceof Integer) {
            typeName = "int";
            formattedValue = value.toString();
        } else if (value instanceof String) {
            typeName = "string";
            formattedValue = (String) value;
        } else if (value instanceof Double) {
            typeName = "double";
            formattedValue = value.toString();
        } else if (value instanceof Boolean) {
            typeName = "boolean";
            formattedValue = value.toString();
        } else {
            throw new IllegalArgumentException("unsupported value type for key'" + key + "':" + value.getClass().getName());
        }

        return key + ":" + formattedValue + " as " + typeName;

    }

}
