package pl.piotrtrybala.sdk.results.types;

import pl.piotrtrybala.sdk.results.BaseResult;
import pl.piotrtrybala.sdk.results.Parser;
import pl.piotrtrybala.sdk.results.Result;

public class SelectResult extends BaseResult implements Result, Parser<SelectResult> {
    @Override
    public SelectResult to(String rawResult) {
        return null;
    }
}
