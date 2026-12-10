package pl.piotrtrybala.sdk.client.results;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import pl.piotrtrybala.sdk.client.Error;
import pl.piotrtrybala.sdk.client.ErrorAdapter;
import pl.piotrtrybala.sdk.client.Status;
import pl.piotrtrybala.sdk.client.StatusAdapter;

import java.util.HashMap;

public class BaseResult {

    protected static final Gson GSON = new GsonBuilder()
            .registerTypeAdapter(Status.class, new StatusAdapter())
            .registerTypeAdapter(Error.class, new ErrorAdapter())
            .create();

    protected Status status;
    protected Error error;
    protected HashMap<String, Object> data = new HashMap<>();

    public BaseResult() {}

    protected BaseResult(BaseResult result) {
        this.status = result.status;
        this.error = result.error;
        this.data = result.data;
    }

    @Override
    public String toString() {
        return "BaseResponse{" +
                "status='" + status + '\'' +
                ", error='" + error + '\'' +
                ", data=" + data +
                '}';
    }

    public Status getStatus() {
        return status;
    }

    public Error getError() {
        return error;
    }

    protected HashMap<String, Object> getData() {
        return data;
    }

    public boolean ok() {
        return this.status == Status.OK;
    }

    public boolean error() {
        return this.status != Status.OK;
    }
}
