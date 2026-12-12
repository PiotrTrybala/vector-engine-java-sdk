package pl.piotrtrybala.sdk.results.types;

import pl.piotrtrybala.sdk.results.BaseResult;
import pl.piotrtrybala.sdk.results.Parser;
import pl.piotrtrybala.sdk.results.Result;

public class UseResult extends BaseResult implements Result, Parser<UseResult> {

    public UseResult() {}

    private UseResult(BaseResult result) {
        super(result);
    }

    @Override
    public UseResult to(String rawResult) {
        BaseResult result = GSON.fromJson(rawResult, BaseResult.class);
        return new UseResult(result);
    }
}
