
package ma.banque.service;

import ma.banque.dao.AccountDao;
import ma.banque.model.Account;
import java.util.List;

public class BanqueService {

    private AccountDao dao = new AccountDao();

    // Conversion EUR vers DH
    public double conversion(double montant) {
        double taux = 10.8;
        return montant * taux;
    }

    // Consulter un compte
    public Account consulterCompte(int code) {
        return dao.findByCode(code);
    }

    // Consulter la liste des comptes
    public List<Account> getComptes() {
        return dao.findAll();
    }
}
