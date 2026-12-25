
package ma.banque.ws;

import ma.banque.model.Account;
import ma.banque.service.BanqueService;

import jakarta.jws.WebService;
import java.util.List;

@WebService(
    endpointInterface = "ma.banque.ws.BanqueWebService",
    serviceName = "BanqueService",
    portName = "BanquePort",
    targetNamespace = "http://service.banque/"
)
public class BanqueWebServiceImpl
        implements BanqueWebService {

    private BanqueService service = new BanqueService();

    @Override
    public double conversion(double montant) {
        return service.conversion(montant);
    }

    @Override
    public Account consulterCompte(int code) {
        return service.consulterCompte(code);
    }

    @Override
    public Account[] getComptes() {
        List<Account> comptes = service.getComptes();

        return comptes.toArray(new Account[0]);
    }
}
