import cartes.Carte;
import cartes.animaux.*;
import cartes.obstacles.*;
import game.Plateau;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CarteTest {

    @Test
    void testRecevoirDegats() {
        Hermine h = new Hermine();
        h.recevoirDegats(2);
        assertEquals(1, h.getVie());
    }

    @Test
    void testVieNeTombePasEnNegative() {
        Ecureuil e = new Ecureuil();
        e.recevoirDegats(999);
        assertEquals(0, e.getVie());
    }

    @Test
    void testEstMorte() {
        Ecureuil e = new Ecureuil();
        e.recevoirDegats(1);
        assertTrue(e.estMorte());
    }

    @Test
    void testEstPasEncoreMorte() {
        Grizzly g = new Grizzly();
        g.recevoirDegats(3);
        assertFalse(g.estMorte());
    }

    @Test
    void testCopieConstructeur() {
        Loup l = new Loup();
        Carte copie = new Carte(l);
        assertEquals(l.getNom(), copie.getNom());
        assertEquals(l.getVie(), copie.getVie());
    }
}
