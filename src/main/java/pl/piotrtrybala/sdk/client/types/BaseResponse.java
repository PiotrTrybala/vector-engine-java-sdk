package pl.piotrtrybala.sdk.client.types;

import java.util.HashMap;

public class BaseResponse {

    private String status;
    private String error;
    private HashMap<String, Object> data = new HashMap<>();

    public BaseResponse() {}

    @Override
    public String toString() {
        return "BaseResponse{" +
                "status='" + status + '\'' +
                ", error='" + error + '\'' +
                ", data=" + data +
                '}';
    }
}
