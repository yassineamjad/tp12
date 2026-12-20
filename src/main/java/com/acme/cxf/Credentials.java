package com.acme.cxf;

import java.util.Objects;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.callback.UnsupportedCallbackException;
import org.apache.wss4j.common.ext.WSPasswordCallback;

public record Credentials(String username, String password) {
    public Credentials {
        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            throw new IllegalArgumentException("Configurez les identifiants WS-Security du lab.");
        }
    }

    public static Credentials fromEnvironment() {
        return new Credentials(System.getenv("SOAP_USER"), System.getenv("SOAP_PASSWORD"));
    }

    public CallbackHandler callback() {
        return callbacks -> {
            for (var callback : callbacks) {
                if (!(callback instanceof WSPasswordCallback key) || !Objects.equals(username, key.getIdentifier())) {
                    throw new UnsupportedCallbackException(callback);
                }
                key.setPassword(password);
            }
        };
    }
}
