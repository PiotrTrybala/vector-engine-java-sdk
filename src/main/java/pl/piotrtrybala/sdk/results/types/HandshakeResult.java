package pl.piotrtrybala.sdk.results.types;

import pl.piotrtrybala.sdk.results.BaseResult;
import pl.piotrtrybala.sdk.results.Parser;
import pl.piotrtrybala.sdk.results.Result;

public class HandshakeResult extends BaseResult implements Result, Parser<HandshakeResult> {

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
