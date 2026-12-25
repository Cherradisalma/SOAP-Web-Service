
package ma.banque.ws;

import ma.banque.model.Account;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

@WebService(
    name = "BanqueWebService",
    targetNamespace = "http://service.banque/"
)
public interface BanqueWebService {

    @WebMethod
    double conversion(double montant);

    @WebMethod
    Account consulterCompte(int code);

    @WebMethod
    Account[] getComptes();
}
