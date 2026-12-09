package pl.piotrtrybala.sdk.client.results;

public class QueryResult extends BaseResult implements ResultBuilder<QueryResult> {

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
