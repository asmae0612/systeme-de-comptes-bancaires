package systeme_comptes_bancaires;
import java.util.ArrayList;
import java.util.List;

public class TestCompte {
    public static void main(String[] args) {
        List<CompteBancaire> comptes = new ArrayList<>();

        // Création des comptes
        CompteBancaire c1 = new CompteCourant("Ali", 2000, -500);
        CompteBancaire c2 = new CompteCourant("Sara", 1000, -300);
        CompteBancaire c3 = new CompteEpargne("Yassine", 3000, 4);
        CompteBancaire c4 = new CompteEpargne("Noura", 5000, 3);

        comptes.add(c1);
        comptes.add(c2);
        comptes.add(c3);
        comptes.add(c4);

        System.out.println("--- État Initial ---");
        comptes.forEach(System.out::println);

        // --- SECTION TESTS ---
        try {
            System.out.println("\n--- Exécution des opérations ---");
            c1.deposer(500);
            c2.retirer(200);
            c3.virer(1000, c4);
            
            // Ce retrait devrait lever une exception car 1000 - 2000 = -1000 (dépasse le découvert de -300)
            c2.retirer(2000); 

        } catch (DecouvertDepasseException | CompteInexistantException e) {
            System.err.println("Erreur spécifique : " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erreur générale : " + e.getMessage());
        }

        // Test virement vers compte null
        try {
            c1.virer(100, null);
        } catch (Exception e) {
            System.err.println("Test Virement Null : " + e.getMessage());
        }

        // Mise à jour périodique (Polymorphisme)
        System.out.println("\n--- Application de la mise à jour périodique ---");
        for (CompteBancaire c : comptes) {
            c.appliquerMiseAJourPeriodique();
        }

        comptes.forEach(System.out::println);
    }
}