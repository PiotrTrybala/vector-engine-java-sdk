package pl.piotrtrybala.sdk.client;

import com.google.gson.*;

import java.lang.reflect.Type;

public class ErrorAdapter implements JsonSerializer<Error>, JsonDeserializer<Error> {
    @Override
    public Error deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        if (jsonElement == null || jsonElement.isJsonNull()) {
            return null;
        }

        if (!jsonElement.isJsonPrimitive() || !((JsonPrimitive) jsonElement).isString()) {
            throw new JsonParseException("Excepted string for Status, got: " + jsonElement);
        }

        String value = jsonElement.getAsString();
        for (Error error : Error.values()) {
            if (error.getMessage().equals(value)) {
                return error;
            }
        }

        throw new JsonParseException("unknown status value: " + value);
    }

    @Override
    public JsonElement serialize(Error error, Type type, JsonSerializationContext jsonSerializationContext) {
        if (error == null) return null;
        return new JsonPrimitive(error.getMessage());
    }
}
