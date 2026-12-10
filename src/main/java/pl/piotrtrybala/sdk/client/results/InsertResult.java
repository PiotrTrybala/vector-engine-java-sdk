package pl.piotrtrybala.sdk.client.results;

import java.util.HashMap;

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

        int id = Integer.parseInt((String) data.get("id"));
        float[] vector = (float[]) data.get("vector");
        return new InsertResult(result, id, vector);
    }

    public int getId() {
        return id;
    }

    public float[] getVector() {
        return vector;
    }
}
