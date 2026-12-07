package pl.piotrtrybala.sdk.client.results;

public class HandshakeResult extends BaseResult implements ResultBuilder<HandshakeResult> {

    public HandshakeResult() {}

    private HandshakeResult(BaseResult result) {
        super(result);
    }

    @Override
    public HandshakeResult to(String rawResult) {
        BaseResult result = GSON.fromJson(rawResult, BaseResult.class);
        return new HandshakeResult(result);
    }
}
