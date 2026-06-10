import cartes.Carte;
import cartes.animaux.*;
import game.Plateau;
import org.junit.Test;
import static org.junit.Assert.*;

public class CarteTest {

    @Test
    public void testRecevoirDegats() {
        Hermine h = new Hermine();
        h.recevoirDegats(2);
        assertEquals(1, h.getVie());
    }

    @Test
    public void testVieNeTombePasEnNegative() {
        Ecureuil e = new Ecureuil();
        e.recevoirDegats(999);
        assertEquals(0, e.getVie());
    }

    @Test
    public void testEstMorte() {
        Ecureuil e = new Ecureuil();
        e.recevoirDegats(1);
        assertTrue(e.estMorte());
    }

    @Test
    public void testEstPasEncoreMorte() {
        Grizzly g = new Grizzly();
        g.recevoirDegats(3);
        assertFalse(g.estMorte());
    }

    @Test
    public void testCopieConstructeur() {
        Loup l = new Loup();
        Carte copie = new Carte(l);
        assertEquals(l.getNom(), copie.getNom());
        assertEquals(l.getVie(), copie.getVie());
    }

    @Test
    public void testPouvoirPunaiseReduitAttaqueEnnemi() {
        Plateau plateau = new Plateau();
        Punaise punaise = new Punaise();
        Loup loupAdverse = new Loup();
        plateau.placerCarteJoueur(punaise, 0);
        plateau.placerCarteAdversaire(loupAdverse, 0);
        punaise.activerPouvoir(plateau, 0, true);
        assertEquals(2, loupAdverse.getPuissanceAttaque());
    }
}