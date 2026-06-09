import game.players.Joueur;
import cartes.Carte;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

public class JoueurTest {

    private Joueur joueur;

    @BeforeEach
    void setUp() {
        joueur = new Joueur();
    }

    @Test
    void testPiocheInitialisee() {
        assertEquals(15, joueur.getPioche().getPioche().size());
    }

    @Test
    void testPiocher() {
        int avant = joueur.getMain().getNombreCartes();
        joueur.piocher();
        assertEquals(avant + 1, joueur.getMain().getNombreCartes());
    }

    @Test
    void testGagnerOs() {
        joueur.gagnerOs(3);
        assertEquals(3, joueur.getCompteurOs());
    }

    @Test
    void testGagnerPoint() {
        joueur.gagnerPoint(2);
        assertEquals(2, joueur.getScore());
    }

    @Test
    void testPiocheVideRetourneEmpty() {
        // vider la pioche
        for (int i = 0; i < 15; i++) joueur.piocher();
        Optional<Carte> result = joueur.piocher();
        assertTrue(result.isEmpty());
    }
}