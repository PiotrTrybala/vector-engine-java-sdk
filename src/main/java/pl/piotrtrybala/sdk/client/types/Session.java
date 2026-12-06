package pl.piotrtrybala.sdk.client.types;

import java.util.Date;

public class Session {

    private final String sessionToken;
    private final Date createdAt;

    public Session(String sessionToken, Date createdAt) {
        this.sessionToken = sessionToken;
        this.createdAt = createdAt;
    }

    public String getSessionToken() {
        return sessionToken;
    }

    public Date getCreatedAt() {
        return createdAt;
    }


}
