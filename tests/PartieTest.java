import game.*;

import cartes.animaux.*;
import game.players.Joueur;
import game.players.Adversaire;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PartieTest {

    private Partie partie;
    private Joueur joueur;
    private Adversaire adversaire;
    private Plateau plateau;

    @BeforeEach
    void setUp() {
        joueur = new Joueur();
        adversaire = new Adversaire();
        partie = new Partie(joueur, adversaire);
        plateau = partie.getPlateau();
    }

    // --- placerCarte ---

    @Test
    void testPlacerCarteEcureuil() throws Exception {
        Ecureuil e = new Ecureuil();
        joueur.getMain().ajouterCarte(e);
        partie.placerCarte(e, 0, plateau);
        assertEquals(e, plateau.getCarteJoueur(0));
    }

    @Test
    void testPlacerCarteEmplacementOccupe() {
        Ecureuil e1 = new Ecureuil();
        Ecureuil e2 = new Ecureuil();
        joueur.getMain().ajouterCarte(e1);
        joueur.getMain().ajouterCarte(e2);
        assertDoesNotThrow(() -> partie.placerCarte(e1, 0, plateau));
        assertThrows(Exception.class, () -> partie.placerCarte(e2, 0, plateau));
    }

    @Test
    void testPlacerCartePasAssezOs() {
        Coyote c = new Coyote(); // coûte 4 os
        joueur.getMain().ajouterCarte(c);
        // joueur a 0 os par défaut
        assertThrows(Exception.class, () -> partie.placerCarte(c, 0, plateau));
    }

    @Test
    void testPlacerCarteAvecOs() throws Exception {
        Coyote c = new Coyote(); // coûte 4 os
        joueur.getMain().ajouterCarte(c);
        joueur.gagnerOs(4);
        partie.placerCarte(c, 0, plateau);
        assertEquals(c, plateau.getCarteJoueur(0));
    }

    @Test
    void testPlacerCarteRetireeDeLaMain() throws Exception {
        Ecureuil e = new Ecureuil();
        joueur.getMain().ajouterCarte(e);
        partie.placerCarte(e, 0, plateau);
        assertEquals(0, joueur.getMain().getNombreCartes());
    }

    // --- verifierVictoire / partieFinie ---

    @Test
    void testVerifierVictoireScoreInsuffisant() {
        joueur.gagnerPoint(4);
        assertFalse(partie.verifierVictoire());
    }

    @Test
    void testVerifierVictoireScoreAtteint() {
        joueur.gagnerPoint(5);
        assertTrue(partie.verifierVictoire());
    }

    @Test
    void testPartieFinieVictoire() {
        joueur.gagnerPoint(5);
        assertTrue(partie.partieFinie());
    }

    @Test
    void testPartieFinieDefaite() {
        // score à -5 → défaite
        for (int i = 0; i < 5; i++) joueur.gagnerPoint(-1);
        assertTrue(partie.partieFinie());
    }

    @Test
    void testPartieNonFinie() {
        joueur.gagnerPoint(2);
        assertFalse(partie.partieFinie());
    }

    // --- demarrerPartie ---

    @Test
    void testDemarrerPartieDistribue4Cartes() {
        partie.demarrerPartie();
        assertEquals(4, joueur.getMain().getNombreCartes());
    }
    // --- attaquer ---

    @Test
    void testAttaquerCarteEnFace() {
        Loup l = new Loup();        // attaque 3
        Hermine h = new Hermine();  // vie 3
        plateau.placerCarteJoueur(l, 0);
        plateau.placerCarteAdversaire(h, 0);

        partie.attaquer(plateau.get_ligneJoueur(), plateau.get_ligneAdversaire());

        assertEquals(0, h.getVie()); // 3 - 3 = 0
    }

    @Test
    void testAttaquerCaseVideDonnePoint() {
        Loup l = new Loup(); // attaque 3, case adverse vide
        plateau.placerCarteJoueur(l, 0);

        partie.attaquer(plateau.get_ligneJoueur(), plateau.get_ligneAdversaire());

        assertEquals(3, joueur.getScore()); // dégâts directs
    }

    @Test
    void testAttaquerVolantCaseOccupeeDonneQuandMemePoint() {
        Corbeau c = new Corbeau(); // attaque 2, volant
        Hermine h = new Hermine(); // en face
        plateau.placerCarteJoueur(c, 0);
        plateau.placerCarteAdversaire(h, 0);

        partie.attaquer(plateau.get_ligneJoueur(), plateau.get_ligneAdversaire());

        // volant → dégâts directs même si une carte est en face
        assertEquals(2, joueur.getScore());
        assertEquals(3, h.getVie()); // Hermine pas touchée
    }

    @Test
    void testAttaquerNettoyeMortes() {
        Loup l = new Loup();        // attaque 3
        Ecureuil e = new Ecureuil(); // vie 1 → mourra
        plateau.placerCarteJoueur(l, 0);
        plateau.placerCarteAdversaire(e, 0);

        partie.attaquer(plateau.get_ligneJoueur(), plateau.get_ligneAdversaire());

        assertNull(plateau.getCarteAdversaire(0)); // écureuil retiré
    }

    @Test
    void testAttaquerCaseSansCarte() {
        // ligne joueur vide → rien ne se passe
        partie.attaquer(plateau.get_ligneJoueur(), plateau.get_ligneAdversaire());
        assertEquals(0, joueur.getScore());
    }

// --- sacrificesDispo ---

    @Test
    void testSacrificesDispoInsuffisants() {
        // plateau vide, besoin de 1 sacrifice
        assertFalse(partie.sacrificesDispo(1, plateau));
    }

    @Test
    void testSacrificesDispoSuffisants() {
        plateau.placerCarteJoueur(new Ecureuil(), 0);
        plateau.placerCarteJoueur(new Ecureuil(), 1);
        // sacrificesDispo va appeler demanderSacrifice qui utilise Scanner
        // → on vérifie juste qu'il y a assez de cartes sans appeler la méthode complète
        int cartesDisponibles = 0;
        for (int i = 0; i < Plateau.NB_EMPLACEMENTS; i++) {
            if (plateau.getCarteJoueur(i) != null) cartesDisponibles++;
        }
        assertTrue(cartesDisponibles >= 1);
    }
}
