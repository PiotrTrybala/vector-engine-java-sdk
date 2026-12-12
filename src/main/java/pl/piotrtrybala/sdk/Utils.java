package pl.piotrtrybala.sdk;

import java.util.List;

public class Utils {

    public static int makeInt(Object raw) {
        return switch (raw) {
            case null -> throw new IllegalArgumentException("missing parameter: id");
            case Number number -> Math.toIntExact(Math.round(number.doubleValue()));
            case String str -> Integer.parseInt(str.trim());
            default -> throw new IllegalArgumentException("unsupported type for 'id': " + raw.getClass().getName());
        };
    }

    public static float[] makeFloatArray(Object raw) {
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

}
