import cartes.animaux.Ecureuil;
import cartes.Carte;
import game.Plateau;
import org.junit.Test;
import static org.junit.Assert.*;

public class PlateauTest {

    @Test
    public void testPlateauInitialisé() {
        Plateau p = new Plateau();
        for (int i = 0; i < Plateau.NB_EMPLACEMENTS; i++) {
            assertNull(p.getCarteJoueur(i));
            assertNull(p.getCarteAdversaire(i));
        }
    }

    @Test
    public void testPlacerCarteJoueur() {
        Plateau p = new Plateau();
        Carte ecureuil = new Ecureuil();
        p.placerCarteJoueur(ecureuil, 0);
        assertNotNull(p.getCarteJoueur(0));
        assertEquals("Ecureuil", p.getCarteJoueur(0).getNom());
    }

    @Test
    public void testEmplacementLibre() {
        Plateau p = new Plateau();
        assertTrue(p.emplacementLibreJoueur(0));
        p.placerCarteJoueur(new Ecureuil(), 0);
        assertFalse(p.emplacementLibreJoueur(0));
    }

    @Test
    public void testRetirerCarte() {
        Plateau p = new Plateau();
        p.placerCarteJoueur(new Ecureuil(), 1);
        p.retirerCarteJoueur(1);
        assertNull(p.getCarteJoueur(1));
    }

    @Test
    public void testNettoyerMortes() {
        Plateau p = new Plateau();
        Carte ecureuil = new Ecureuil(); // PV: 1
        p.placerCarteJoueur(ecureuil, 0);
        ecureuil.recevoirDegats(10);     // on la tue
        p.nettoyerMortes();
        assertNull(p.getCarteJoueur(0)); // la case doit être vide
    }

    @Test
    public void testPositionInvalide() {
        Plateau p = new Plateau();
        Carte ecureuil = new Ecureuil();
        p.placerCarteJoueur(ecureuil, 5); // position invalide
        // aucun crash, et le plateau reste intact
        for (int i = 0; i < Plateau.NB_EMPLACEMENTS; i++) {
            assertNull(p.getCarteJoueur(i));
        }
    }
}