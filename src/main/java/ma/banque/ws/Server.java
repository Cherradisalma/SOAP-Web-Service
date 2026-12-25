
package ma.banque.ws;

import jakarta.xml.ws.Endpoint;

public class Server {

    public static void main(String[] args) {

        String adresse =
            "http://localhost:8080/BanqueWS";

        Endpoint.publish(
            adresse,
            new BanqueWebServiceImpl()
        );

        System.out.println("Serveur SOAP démarré !");
        System.out.println(
            "WSDL : " + adresse + "?wsdl"
        );
    }
}
