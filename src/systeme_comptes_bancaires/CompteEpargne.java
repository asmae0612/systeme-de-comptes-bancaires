package systeme_comptes_bancaires;
public class CompteEpargne extends CompteBancaire {
    private double tauxInteret; // ex: 4 pour 4%

    public CompteEpargne(String nomClient, double solde, double tauxInteret) {
        super(nomClient, solde);
        this.tauxInteret = tauxInteret;
    }

    public double calculerInteretsAnnuels() {
        return solde * tauxInteret / 100;
    }

    @Override
    public void appliquerMiseAJourPeriodique() {
        solde += calculerInteretsAnnuels();
    }

    @Override
    public String toString() {
        return "[Epargne] " + super.toString() + " | Taux: " + tauxInteret + "%";
    }
}
