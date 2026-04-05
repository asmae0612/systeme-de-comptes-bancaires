package systeme_comptes_bancaires;

import java.time.LocalDate;

public abstract class CompteBancaire {
    protected double solde;
    protected int code;
    protected String nomClient;
    protected LocalDate dateCreation;

    private static int compteur = 0;

    public CompteBancaire(String nomClient) {
        this(nomClient, 0);
    }

    public CompteBancaire(String nomClient, double soldeInitial) {
        this.nomClient = nomClient;
        this.solde = soldeInitial;
        this.code = ++compteur;
        this.dateCreation = LocalDate.now();
    }

    public void deposer(double montant) {
        solde += montant;
    }

    // On déclare que cette méthode peut lever une Exception générique
    public void retirer(double montant) throws Exception {
        if (solde < montant)
            throw new Exception("Solde insuffisant");
        solde -= montant;
    }

    public void virer(double montant, CompteBancaire destinataire) throws CompteInexistantException, Exception {
        if (destinataire == null)
            throw new CompteInexistantException("Compte destinataire inexistant");
        
        this.retirer(montant); // Retire du compte actuel
        destinataire.deposer(montant); // Dépose sur le compte cible
    }

    public abstract void appliquerMiseAJourPeriodique();

    @Override
    public String toString() {
        return "Code: " + code + " | Client: " + nomClient + " | Solde: " + solde + " MAD";
    }
}
