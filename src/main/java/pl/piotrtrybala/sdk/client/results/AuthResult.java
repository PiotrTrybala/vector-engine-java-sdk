package pl.piotrtrybala.sdk.client.results;

import java.util.HashMap;

public class AuthResult extends BaseResult implements ResultBuilder<AuthResult> {

    private int userId;
    private String username;
    private String sessionToken;

    private AuthResult(BaseResult result, int userId, String username, String sessionToken) {
        super(result);
        this.userId = userId;
        this.username = username;
        this.sessionToken = sessionToken;
    }

    public AuthResult() {}

    @Override
    public AuthResult to(String rawResult) {

        BaseResult result = GSON.fromJson(rawResult, BaseResult.class);

        HashMap<String, Object> data = result.getData();

        int userId = Integer.parseInt((String) data.get("userId"));
        String username = (String) data.get("username");
        String sessionToken = (String) data.get("sessionToken");

        return new AuthResult(result, userId, username, sessionToken);
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getSessionToken() {
        return sessionToken;
    }
}
