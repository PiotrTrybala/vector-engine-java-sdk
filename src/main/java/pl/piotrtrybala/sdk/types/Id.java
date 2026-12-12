package pl.piotrtrybala.sdk.types;

import pl.piotrtrybala.sdk.Utils;

import java.util.Arrays;

public class Id {
    private final IdType type;
    private final Object value;

    public Id(IdType type, Object value) {
        this.type = type;
        this.value = value;
    }

    public IdType getType() {
        return type;
    }

    public Object getValue() {
        return value;
    }

    @Override
    public String toString() {
        if (type == IdType.INT) {
            return "id = " + (int) this.getValue();
        } else {
            float[] vector = Utils.makeFloatArray(this.getValue());
            return "vector = " + Arrays.toString(vector);
        }
    }
}
