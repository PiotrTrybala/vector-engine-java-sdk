package pl.piotrtrybala.sdk.results;

public interface Parser<T> {
    T to(String source);
}
