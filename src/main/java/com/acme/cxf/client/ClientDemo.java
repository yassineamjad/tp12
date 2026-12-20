package com.acme.cxf.client;

import com.acme.cxf.Credentials;
import com.acme.cxf.api.HelloService;
import java.util.Map;
import org.apache.cxf.jaxws.JaxWsProxyFactoryBean;
import org.apache.cxf.ws.security.wss4j.WSS4JOutInterceptor;
import org.apache.wss4j.common.ConfigurationConstants;

public class ClientDemo {
    public static void main(String[] args) {
        String endpoint = args.length == 0 ? "http://127.0.0.1:18219/services/hello" : args[0];
        var client = client(endpoint, Credentials.fromEnvironment());
        System.out.println(client.sayHello("Client Java"));
        System.out.println(client.findPersonById("P-777").getName());
    }

    public static HelloService client(String address, Credentials credentials) {
        var factory = new JaxWsProxyFactoryBean();
        factory.setServiceClass(HelloService.class);
        factory.setAddress(address);
        if (credentials != null) {
            factory.getOutInterceptors().add(new WSS4JOutInterceptor(Map.of(
                    ConfigurationConstants.ACTION, ConfigurationConstants.USERNAME_TOKEN,
                    ConfigurationConstants.USER, credentials.username(),
                    ConfigurationConstants.PASSWORD_TYPE, "PasswordDigest",
                    ConfigurationConstants.PW_CALLBACK_REF, credentials.callback())));
        }
        return (HelloService) factory.create();
    }
}
