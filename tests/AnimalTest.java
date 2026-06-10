import cartes.animaux.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class AnimalTest {

    @Test
    public void testStatsChat() {
        Chat c = new Chat();
        assertEquals("Chat", c.getNom());
        assertEquals(1, c.getVie());
        assertEquals(0, c.getPuissanceAttaque());
        assertEquals(1, c.getSang());
        assertEquals(0, c.getOs());
        assertFalse(c.estVolant());
    }

    @Test
    public void testStatsCorbeau() {
        Corbeau c = new Corbeau();
        assertEquals(3, c.getVie());
        assertEquals(2, c.getPuissanceAttaque());
        assertTrue(c.estVolant());
    }

    @Test
    public void testStatsGrizzly() {
        Grizzly g = new Grizzly();
        assertEquals(6, g.getVie());
        assertEquals(4, g.getPuissanceAttaque());
        assertEquals(3, g.getSang());
    }

    @Test
    public void testAttaquer() {
        Loup l = new Loup();
        Hermine h = new Hermine();
        l.attaquer(h);
        assertEquals(0, h.getVie());
    }

    @Test
    public void testSubirEffetPuant() {
        Loup l = new Loup();
        l.subirEffetPuant();
        assertEquals(2, l.getPuissanceAttaque());
    }

    @Test
    public void testSubirEffetPuantPasSousZero() {
        Ecureuil e = new Ecureuil();
        e.subirEffetPuant();
        assertEquals(0, e.getPuissanceAttaque());
    }

    @Test
    public void testReduireAttaque() {
        Grizzly g = new Grizzly();
        g.reduireAttaque(2);
        assertEquals(2, g.getPuissanceAttaque());
    }
}