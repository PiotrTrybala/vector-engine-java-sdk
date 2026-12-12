package pl.piotrtrybala.sdk.results.types;

import pl.piotrtrybala.sdk.results.BaseResult;
import pl.piotrtrybala.sdk.results.Parser;
import pl.piotrtrybala.sdk.results.Result;

import java.util.HashMap;
import java.util.List;

public class SelectResult extends BaseResult implements Result, Parser<SelectResult> {

    public SelectResult() {}

    private SelectResult(BaseResult result) {
        super(result);
    }

    @Override
    public SelectResult to(String rawResult) {
        BaseResult result = GSON.fromJson(rawResult, BaseResult.class);
        return new SelectResult(result);
    }
}
