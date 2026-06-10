
import game.players.Joueur;
import cartes.Carte;
import org.junit.Test;
import java.util.Optional;
import static org.junit.Assert.*;

public class JoueurTest {

    @Test
    public void testPiocheInitialisee() {
        Joueur joueur = new Joueur(); // Instanciation locale
        assertEquals(15, joueur.getPioche().getPioche().size());
    }

    @Test
    public void testPiocher() {
        Joueur joueur = new Joueur();
        int avant = joueur.getMain().getNombreCartes();
        joueur.piocher();
        assertEquals(avant + 1, joueur.getMain().getNombreCartes());
    }

    @Test
    public void testGagnerOs() {
        Joueur joueur = new Joueur();
        joueur.gagnerOs(3);
        assertEquals(3, joueur.getCompteurOs());
    }

    @Test
    public void testGagnerPoint() {
        Joueur joueur = new Joueur();
        joueur.gagnerPoint(2);
        assertEquals(2, joueur.getScore());
    }

    @Test
    public void testPiocheVideRetourneEmpty() {
        Joueur joueur = new Joueur();
        // Vider la pioche
        for (int i = 0; i < 15; i++) joueur.piocher();
        Optional<Carte> result = joueur.piocher();
        assertTrue(result.isEmpty());
    }
}