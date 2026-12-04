package pl.piotrtrybala.sdk;

import java.util.Date;

public class ClientSession {

    private final String sessionToken;
    private final Date createdAt;

    public ClientSession(String sessionToken, Date createdAt) {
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
