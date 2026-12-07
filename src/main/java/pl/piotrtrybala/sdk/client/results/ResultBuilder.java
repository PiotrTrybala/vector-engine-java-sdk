package pl.piotrtrybala.sdk.client.results;

public interface ResultBuilder<T> {
    T to(String rawResult);
}
