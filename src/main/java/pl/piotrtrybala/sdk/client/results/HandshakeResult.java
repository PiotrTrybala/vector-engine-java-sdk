package pl.piotrtrybala.sdk.client.results;

public class HandshakeResult extends BaseResult implements ResultBuilder<HandshakeResult> {
    @Override
    public HandshakeResult to(String rawResult) {
        BaseResult base = GSON.fromJson(rawResult, BaseResult.class);
        return (HandshakeResult) base;
    }
}
