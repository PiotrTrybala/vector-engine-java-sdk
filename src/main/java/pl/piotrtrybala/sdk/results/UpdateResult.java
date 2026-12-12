package pl.piotrtrybala.sdk.results;

public class UpdateResult extends BaseResult implements ResultBuilder<UpdateResult> {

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
