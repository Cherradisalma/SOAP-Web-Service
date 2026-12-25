
package ma.banque.model;

public class Account {

    private int code;
    private String titulaire;
    private double solde;

    
    // constructeurs sans et avec parameters
    public Account() {
    }

    public Account(int code, String titulaire, double solde) {
        this.code = code;
        this.titulaire = titulaire;
        this.solde = solde;
    }

    // getters & setters
    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public void setTitulaire(String titulaire) {
        this.titulaire = titulaire;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }
}
