import cartes.animaux.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AnimalTest {

    @Test
    void testStatsChat() {
        Chat c = new Chat();
        assertEquals("Chat", c.getNom());
        assertEquals(1, c.getVie());
        assertEquals(0, c.getPuissanceAttaque());
        assertEquals(1, c.getSang());
        assertEquals(0, c.getOs());
        assertFalse(c.estVolant());
    }

    @Test
    void testStatsCorbeau() {
        Corbeau c = new Corbeau();
        assertEquals(3, c.getVie());
        assertEquals(2, c.getPuissanceAttaque());
        assertTrue(c.estVolant());
    }

    @Test
    void testStatsGrizzly() {
        Grizzly g = new Grizzly();
        assertEquals(6, g.getVie());
        assertEquals(4, g.getPuissanceAttaque());
        assertEquals(3, g.getSang());
    }

    @Test
    void testAttaquer() {
        Loup l = new Loup();
        Hermine h = new Hermine();
        l.attaquer(h);
        assertEquals(0, h.getVie()); // Hermine 3PV - 3att = 0
    }

    @Test
    void testSubirEffetPuant() {
        Loup l = new Loup();
        l.subirEffetPuant();
        assertEquals(2, l.getPuissanceAttaque()); // 3 - 1 = 2
    }

    @Test
    void testSubirEffetPuantPasSousZero() {
        Ecureuil e = new Ecureuil();
        e.subirEffetPuant(); // attaque déjà à 0
        assertEquals(0, e.getPuissanceAttaque());
    }

    @Test
    void testReduireAttaque() {
        Grizzly g = new Grizzly();
        g.reduireAttaque(2);
        assertEquals(2, g.getPuissanceAttaque()); // 4 - 2 = 2
    }
}