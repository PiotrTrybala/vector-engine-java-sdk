package pl.piotrtrybala.sdk.client;

import com.google.gson.*;

import java.lang.reflect.Type;

public class StatusAdapter implements JsonSerializer<Status>, JsonDeserializer<Status> {
    @Override
    public Status deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        if (jsonElement == null || jsonElement.isJsonNull()) {
            return null;
        }

        if (!jsonElement.isJsonPrimitive() || !((JsonPrimitive) jsonElement).isString()) {
            throw new JsonParseException("Excepted string for Status, got: " + jsonElement);
        }

        String value = jsonElement.getAsString();
        for (Status status : Status.values()) {
            if (status.getStatus().equals(value)) {
                return status;
            }
        }

        throw new JsonParseException("unknown status value: " + value);
    }

    @Override
    public JsonElement serialize(Status status, Type type, JsonSerializationContext jsonSerializationContext) {
        if (status == null) return null;
        return new JsonPrimitive(status.getStatus());
    }
}
