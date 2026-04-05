package systeme_comptes_bancaires;
public class CompteCourant extends CompteBancaire {
    private double decouvertAutorise; // ex: -500
    private static final double FRAIS_MENSUELS = 50;

    public CompteCourant(String nomClient, double solde, double decouvertAutorise) {
        super(nomClient, solde);
        this.decouvertAutorise = decouvertAutorise;
    }

    @Override
    public void retirer(double montant) throws DecouvertDepasseException {
        if (solde - montant < decouvertAutorise)
            throw new DecouvertDepasseException("Erreur : Découvert autorisé dépassé !");
        solde -= montant;
    }

    @Override
    public void appliquerMiseAJourPeriodique() {
        solde -= FRAIS_MENSUELS;
    }

    @Override
    public String toString() {
        return "[Courant] " + super.toString() + " | Découvert max: " + decouvertAutorise;
    }
}
