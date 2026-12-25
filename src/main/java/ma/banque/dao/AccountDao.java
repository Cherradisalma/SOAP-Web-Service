
package ma.banque.dao;

import ma.banque.model.Account;
import java.util.ArrayList;
import java.util.List;

public class AccountDao {

    private List<Account> comptes = new ArrayList<>();

    public AccountDao() {
        comptes.add(new Account(1, "Salma", 5000));
        comptes.add(new Account(2, "Youssef", 8000));
    }

    // Consulter un compte par son code
    public Account findByCode(int code) {

        for (Account compte : comptes) {
            if (compte.getCode() == code) {
                return compte;
            }
        }

        return null;
    }

    // Consulter tous les comptes
    public List<Account> findAll() {
        return comptes;
    }
}
