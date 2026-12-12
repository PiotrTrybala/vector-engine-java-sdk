package pl.piotrtrybala.sdk.results.types;

import pl.piotrtrybala.sdk.Utils;
import pl.piotrtrybala.sdk.results.BaseResult;
import pl.piotrtrybala.sdk.results.Parser;
import pl.piotrtrybala.sdk.results.Result;

import java.util.Arrays;
import java.util.HashMap;

public class InsertResult extends BaseResult implements Result, Parser<InsertResult> {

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

        int id = Utils.makeInt(data.get("id"));
        float[] vector = Utils.makeFloatArray(data.get("vector"));
        return new InsertResult(result, id, vector);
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
