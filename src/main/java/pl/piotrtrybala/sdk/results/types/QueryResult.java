package pl.piotrtrybala.sdk.results.types;

import pl.piotrtrybala.sdk.results.BaseResult;
import pl.piotrtrybala.sdk.results.Parser;
import pl.piotrtrybala.sdk.results.Result;

public class QueryResult extends BaseResult implements Result, Parser<QueryResult> {

    public QueryResult() {}

    private QueryResult(BaseResult result) {
        super(result);
    }

    @Override
    public QueryResult to(String rawResult) {
        BaseResult result = GSON.fromJson(rawResult, BaseResult.class);
        return new QueryResult(result);
    }
}
