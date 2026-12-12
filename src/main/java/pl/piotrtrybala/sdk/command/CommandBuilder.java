package pl.piotrtrybala.sdk.command;

import pl.piotrtrybala.sdk.types.SDKException;

public interface CommandBuilder {

    String build() throws SDKException;

}
