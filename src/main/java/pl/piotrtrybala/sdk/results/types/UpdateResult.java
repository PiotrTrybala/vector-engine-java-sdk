package pl.piotrtrybala.sdk.results.types;

import pl.piotrtrybala.sdk.results.BaseResult;
import pl.piotrtrybala.sdk.results.Parser;
import pl.piotrtrybala.sdk.results.Result;

public class UpdateResult extends BaseResult implements Result, Parser<UpdateResult> {

    public UpdateResult() {}

    private UpdateResult(BaseResult result) {
        super(result);
    }

    @Override
    public UpdateResult to(String rawResult) {
        BaseResult result = GSON.fromJson(rawResult, BaseResult.class);
        return new UpdateResult(result);
    }
}
