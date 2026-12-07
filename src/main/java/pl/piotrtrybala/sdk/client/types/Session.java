package pl.piotrtrybala.sdk.client.types;

import java.util.Date;

public class Session {

    private final User user;
    private final String sessionToken;
    private final Date createdAt;

    public Session(User user, String sessionToken) {
        this.user = user;
        this.sessionToken = sessionToken;
        this.createdAt = new Date();
    }

    public User getUser() {
        return user;
    }

    public String getSessionToken() {
        return sessionToken;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "Session{" +
                "user=" + user +
                ", sessionToken='" + sessionToken + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
