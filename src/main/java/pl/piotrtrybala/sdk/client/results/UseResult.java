package pl.piotrtrybala.sdk.client.results;

public class UseResult extends BaseResult implements ResultBuilder<UseResult> {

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
