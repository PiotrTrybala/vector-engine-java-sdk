package pl.piotrtrybala.sdk.client.command;

import pl.piotrtrybala.sdk.client.types.ContentType;
import pl.piotrtrybala.sdk.client.types.SDKException;

import java.util.HashMap;

public class CommandFactory {

    public static String prepareCommand(CommandType type, HashMap<String, Object> parameters) throws SDKException {
        String command = "";

        switch(type) {
            case HANDSHAKE -> {
                return "HANDSHAKE;";
            }
            case AUTH -> {

                String username = parameters.get("username").toString();
                if (username == null) {
                    throw new SDKException("missing parameter: username");
                }
                String password = parameters.get("password").toString();
                if (password == null) {
                    throw new SDKException("missing parameter: password");
                }
                return "AUTH " + username + " " + password + ";";
            }
            case QUERY -> {
                String sessionToken = parameters.get("sessionToken").toString();
                if (sessionToken == null) {
                    throw new SDKException("missing parameter: sessionToken");
                }
                return "QUERY " + sessionToken + ";";
            }
            case USE -> {

                String collectionName = parameters.get("collectionName").toString();
                if (collectionName == null) {
                    throw new SDKException("missing parameter: collectionName");
                }

                return "USE " + collectionName + ";";
            }
            case INSERT -> {

                String collectionName = parameters.get("collectionName").toString();
                if (collectionName == null) {
                    throw new SDKException("missing parameter: collectionName");
                }

                String contentType = parameters.get("contentType").toString();
                if (contentType == null) {
                    throw new SDKException("missing parameter: contentType");
                }

                String content = parameters.get("content").toString();
                if (content == null) {
                    throw new SDKException("missing parameter: content");
                }

                return "INSERT INTO " + collectionName + " TYPE " + contentType + " BEGIN `" + content + "` END;";
            }
            default -> {
                return null;
            }
        }
    }


}
