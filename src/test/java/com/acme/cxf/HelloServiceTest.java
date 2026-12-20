package com.acme.cxf;

import com.acme.cxf.client.ClientDemo;
import jakarta.xml.ws.soap.SOAPFaultException;
import java.net.ServerSocket;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HelloServiceTest {
    @Test
    void publishesContractAndRequiresUsernameToken() throws Exception {
        int port;
        try (var socket = new ServerSocket(0, 1, java.net.InetAddress.getLoopbackAddress())) {
            port = socket.getLocalPort();
        }
        String address = "http://127.0.0.1:" + port + "/services/hello";
        var credential = new Credentials("student", "soap-test-fixture");
        var server = Server.publish(address, credential);
        try {
            var wsdl = HttpClient.newHttpClient().send(HttpRequest.newBuilder(URI.create(address + "?wsdl")).build(),
                    HttpResponse.BodyHandlers.ofString());
            assertEquals(200, wsdl.statusCode());
            assertTrue(wsdl.body().contains("FindPerson"));
            var client = ClientDemo.client(address, credential);
            assertEquals("Bonjour, Ada", client.sayHello("Ada"));
            assertEquals("Ada Lovelace", client.findPersonById("P-777").getName());
            assertThrows(SOAPFaultException.class, () -> ClientDemo.client(address, null).sayHello("Ada"));
        } finally {
            server.destroy();
        }
    }
}
