package pl.piotrtrybala.sdk.client.results;

import java.util.HashMap;

public class AuthResult extends BaseResult implements ResultBuilder<AuthResult> {

    private final int userId;
    private final String username;
    private final String sessionToken;

    public AuthResult(int userId, String username, String sessionToken) {
        this.userId = userId;
        this.username = username;
        this.sessionToken = sessionToken;
    }

    @Override
    public AuthResult to(String rawResult) {

        BaseResult result = GSON.fromJson(rawResult, BaseResult.class);

        HashMap<String, Object> data = result.getData();

        int userId = (int) data.get("userId");
        String username = (String) data.get("username");
        String sessionToken = (String) data.get("sessionToken");

        return new AuthResult(userId, username, sessionToken);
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
