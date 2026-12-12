package pl.piotrtrybala.sdk.results;

public interface ResultBuilder<T> {
    T to(String rawResult);
}
