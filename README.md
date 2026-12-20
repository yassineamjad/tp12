# Microservices TP 12 · CXF code-first et WS-Security

Lancez `mvn test` pour vérifier le contrat publié, le proxy Java et la protection UsernameToken.

Définissez `SOAP_USER` et `SOAP_PASSWORD` dans deux terminaux. Lancez `mvn compile exec:java -Dexec.mainClass=com.acme.cxf.Server` pour le serveur local, puis `mvn compile exec:java -Dexec.mainClass=com.acme.cxf.client.ClientDemo` pour le client.

Le dossier `soapui/` contient le contrat WSDL exporté et un projet avec les deux requêtes. Dans SoapUI, importez le projet ou `http://127.0.0.1:18219/services/hello?wsdl`. Configurez une sécurité sortante UsernameToken avec PasswordDigest, nonce et Created, puis envoyez les opérations `SayHello` et `FindPerson`. Le WSDL décrit les opérations et les messages XML. UDDI désigne un registre historique qui pouvait servir à référencer des services et leurs contrats.

Le test Maven a vérifié le WSDL, le proxy Java et la réponse aux deux opérations. Pour une requête SoapUI, appliquez le profil de sécurité sortant de votre installation avant l’envoi.
