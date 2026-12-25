
package ma.banque.client;

import ma.banque.model.Account;
import ma.banque.ws.BanqueWebService;

import jakarta.xml.ws.Service;
import javax.xml.namespace.QName;
import java.net.URL;

public class Client {

    public static void main(String[] args) {

        try {
            // 1. Adresse du WSDL
            URL wsdlURL = new URL(
                "http://localhost:8080/BanqueWS?wsdl"
            );

            // 2. Nom du service SOAP
            QName serviceQName = new QName(
                "http://service.banque/",
                "BanqueService"
            );

            // 3. Nom du port SOAP
            QName portQName = new QName(
                "http://service.banque/",
                "BanquePort"
            );

            // 4. Création du service
            Service service = Service.create(
                wsdlURL,
                serviceQName
            );

            // 5. Création du proxy client
            BanqueWebService banque =
                service.getPort(
                    portQName,
                    BanqueWebService.class
                );

            System.out.println("Connexion au Web Service réussie");

            // =========================
            // TEST 1 : CONVERSION
            // =========================

            double montant = 100;

            double resultat = banque.conversion(montant);

            System.out.println("\n--- Conversion ---");
            System.out.println(
                montant + " EUR = " + resultat + " DH"
            );

            // =========================
            // TEST 2 : CONSULTER COMPTE
            // =========================

            int code = 1;

            Account compte = banque.consulterCompte(code);

            System.out.println("\n--- Consultation compte ---");

            if (compte != null) {

                System.out.println(
                    "Code : " + compte.getCode()
                );

                System.out.println(
                    "Titulaire : " + compte.getTitulaire()
                );

                System.out.println(
                    "Solde : " + compte.getSolde() + " DH"
                );

            } else {
                System.out.println("Compte introuvable");
            }

            // =========================
            // TEST 3 : LISTE COMPTES
            // =========================

            Account[] comptes = banque.getComptes();

            System.out.println("\n--- Liste des comptes ---");

            for (Account c : comptes) {

                System.out.println(
                    "Code : " + c.getCode()
                    + " | Titulaire : " + c.getTitulaire()
                    + " | Solde : " + c.getSolde() + " DH"
                );
            }

        } catch (Exception e) {

            System.out.println(
                "Erreur lors de l'appel au Web Service SOAP"
            );

            e.printStackTrace();
        }
    }
}
