package pl.piotrtrybala.sdk.client.results;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class InsertResult extends BaseResult implements ResultBuilder<InsertResult> {

    private int id;
    private float[] vector;

    public InsertResult() {}

    private InsertResult(BaseResult result, int id, float[] vector) {
        super(result);
        this.id = id;
        this.vector = vector;
    }


    @Override
    public InsertResult to(String rawResult) {
        BaseResult result = GSON.fromJson(rawResult, BaseResult.class);

        HashMap<String, Object> data = result.getData();

        int id = extractInt(data.get("id"));
        float[] vector = extractFloatArray(data.get("vector"));
        return new InsertResult(result, id, vector);
    }

    private int extractInt(Object raw) {
        return switch (raw) {
            case null -> throw new IllegalArgumentException("missing parameter: id");
            case Number number -> Math.toIntExact(Math.round(number.doubleValue()));
            case String str -> Integer.parseInt(str.trim());
            default -> throw new IllegalArgumentException("unsupported type for 'id': " + raw.getClass().getName());
        };
    }

    private static float[] extractFloatArray(Object raw) {
        switch (raw) {
            case null -> {
                return null;
            }
            case float[] arr -> {
                return arr;
            }
            case List<?> list -> {
                float[] result = new float[list.size()];
                for (int i = 0; i < list.size(); i++) {
                    Object item = list.get(i);
                    if (!(item instanceof Number number)) {
                        throw new IllegalArgumentException("Non-numeric element in 'vector' at index " + i);
                    }
                    result[i] = number.floatValue();
                }
                return result;
            }
            default -> {
            }
        }
        throw new IllegalArgumentException("Unsupported type for 'vector': " + raw.getClass().getName());
    }

    public int getId() {
        return id;
    }

    public float[] getVector() {
        return vector;
    }

    @Override
    public String toString() {
        return "InsertResult{" +
                "id=" + id +
                ", vector=" + Arrays.toString(vector) +
                '}';
    }
}
