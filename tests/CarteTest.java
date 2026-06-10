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
    @Test
    public void testPouvoirPunaiseReduitAttaqueEnnemi() {
        // Arrange : Une punaise face à un Loup (3 ATK de base)
        Plateau plateau = new Plateau();
        Punaise punaise = new Punaise();
        Loup loupAdverse = new Loup();

        plateau.placerCarteJoueur(punaise, 0);
        plateau.placerCarteAdversaire(loupAdverse, 0);

        // Act : Déclenchement du pouvoir Puant
        punaise.activerPouvoir(plateau, 0, true);

        // Assert : L'attaque du loup doit être descendue à 2
        assertEquals(2, loupAdverse.getPuissanceAttaque());
    }
}
