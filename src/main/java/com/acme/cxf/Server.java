package com.acme.cxf;

import com.acme.cxf.api.HelloService;
import com.acme.cxf.impl.HelloServiceImpl;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;
import org.apache.cxf.ws.security.wss4j.WSS4JInInterceptor;
import org.apache.wss4j.common.ConfigurationConstants;

public class Server {
    public static void main(String[] args) throws Exception {
        String address = args.length == 0 ? "http://127.0.0.1:18219/services/hello" : args[0];
        var server = publish(address, Credentials.fromEnvironment());
        Runtime.getRuntime().addShutdownHook(new Thread(server::destroy));
        System.out.println("WSDL : " + address + "?wsdl");
        new CountDownLatch(1).await();
    }

    public static org.apache.cxf.endpoint.Server publish(String address, Credentials credentials) {
        var factory = new JaxWsServerFactoryBean();
        factory.setServiceClass(HelloService.class);
        factory.setServiceBean(new HelloServiceImpl());
        factory.setAddress(address);
        factory.getInInterceptors().add(new WSS4JInInterceptor(Map.of(
                ConfigurationConstants.ACTION, ConfigurationConstants.USERNAME_TOKEN,
                ConfigurationConstants.PASSWORD_TYPE, "PasswordDigest",
                ConfigurationConstants.PW_CALLBACK_REF, credentials.callback())));
        return factory.create();
    }
}
