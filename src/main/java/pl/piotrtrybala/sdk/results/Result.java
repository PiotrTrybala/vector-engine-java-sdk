package pl.piotrtrybala.sdk.results;

public interface Result<T> {
    T to(String source);
}
