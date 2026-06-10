import cartes.animaux.*;
import cartes.Carte;
import game.Plateau;
import org.junit.Test;
import static org.junit.Assert.*;

public class PouvoirsTest {

    // ===== NOMBREUSES VIES (Chat) =====

    @Test
    public void testChatResteApresSacrifice() {
        Plateau plateau = new Plateau();
        Chat chat = new Chat();
        plateau.placerCarteJoueur(chat, 0);
        chat.activerPouvoir(plateau, 0, true);
        assertNotNull(plateau.getCarteJoueur(0));
        assertEquals("Chat", plateau.getCarteJoueur(0).getNom());
    }

    @Test
    public void testChatAppliquerNombreusesVies() {
        Chat chat = new Chat();
        assertTrue(chat.appliquerNombreusesVies());
    }

    @Test
    public void testAutreCarteNAppliquesPasNombreusesVies() {
        Ecureuil ecureuil = new Ecureuil();
        assertFalse(ecureuil.appliquerNombreusesVies());
    }

    // ===== CROISSANCE (Louveteau) =====

    @Test
    public void testLouvetauNeSePasTransformeAuPremierTour() {
        Plateau plateau = new Plateau();
        Louveteau louveteau = new Louveteau();
        plateau.placerCarteJoueur(louveteau, 0);
        louveteau.activerPouvoir(plateau, 0, true);
        assertEquals("Louveteau", plateau.getCarteJoueur(0).getNom());
    }

    @Test
    public void testLouvetauSeTransformeEnLoupAuDeuxiemeTour() {
        Plateau plateau = new Plateau();
        Louveteau louveteau = new Louveteau();
        plateau.placerCarteJoueur(louveteau, 0);
        louveteau.activerPouvoir(plateau, 0, true);
        louveteau.activerPouvoir(plateau, 0, true);
        assertEquals("Loup", plateau.getCarteJoueur(0).getNom());
    }

    @Test
    public void testLouvetauAppliquerCroissance() {
        Louveteau louveteau = new Louveteau();
        assertTrue(louveteau.appliquerCroissance());
    }

    // ===== COUREUR (Elan) =====

    @Test
    public void testElanSeDeplaceDroite() {
        Plateau plateau = new Plateau();
        Elan elan = new Elan();
        plateau.placerCarteJoueur(elan, 0);
        elan.activerPouvoir(plateau, 0, true);
        assertNull(plateau.getCarteJoueur(0));
        assertNotNull(plateau.getCarteJoueur(1));
        assertEquals("Elan", plateau.getCarteJoueur(1).getNom());
    }

    @Test
    public void testElanSeDeplaceGaucheQuandDroiteBloquee() {
        Plateau plateau = new Plateau();
        Elan elan = new Elan();
        plateau.placerCarteJoueur(elan, 1);
        plateau.placerCarteJoueur(new Ecureuil(), 2);
        elan.activerPouvoir(plateau, 1, true);
        assertNull(plateau.getCarteJoueur(1));
        assertNotNull(plateau.getCarteJoueur(0));
        assertEquals("Elan", plateau.getCarteJoueur(0).getNom());
    }

    @Test
    public void testElanNeBougePasQuandToutBloque() {
        Plateau plateau = new Plateau();
        Elan elan = new Elan();
        plateau.placerCarteJoueur(new Ecureuil(), 0);
        plateau.placerCarteJoueur(elan, 1);
        plateau.placerCarteJoueur(new Ecureuil(), 2);
        elan.activerPouvoir(plateau, 1, true);
        assertNotNull(plateau.getCarteJoueur(1));
        assertEquals("Elan", plateau.getCarteJoueur(1).getNom());
    }

    @Test
    public void testElanAppliquerCoureur() {
        Elan elan = new Elan();
        assertTrue(elan.appliquerCoureur());
    }

    // ===== CONTACT MORTEL (Vipere) =====

    @Test
    public void testVipereContactMortelTueCible() {
        Plateau plateau = new Plateau();
        Vipere vipere = new Vipere();
        Ecureuil cible = new Ecureuil();
        plateau.placerCarteJoueur(vipere, 0);
        plateau.placerCarteAdversaire(cible, 0);
        vipere.activerPouvoir(plateau, 0, true);
        assertTrue(cible.estMorte());
    }

    @Test
    public void testVipereAppliquerContactMortel() {
        Vipere vipere = new Vipere();
        assertTrue(vipere.appliquerContactMortel());
    }

    @Test
    public void testAutreCarteNAppliquesPasContactMortel() {
        Loup loup = new Loup();
        assertFalse(loup.appliquerContactMortel());
    }

    // ===== PIQUES POINTUES (Porcepic) =====

    @Test
    public void testPorcepicSubirPiquesPointues() {
        Porcepic porcepic = new Porcepic();
        assertTrue(porcepic.subirPiquesPointues());
    }

    @Test
    public void testAutreCarteNePasSubirPiquesPointues() {
        Ecureuil ecureuil = new Ecureuil();
        assertFalse(ecureuil.subirPiquesPointues());
    }

    @Test
    public void testPorcepicInflige1DegatAAttaquant() {
        Loup attaquant = new Loup();
        Porcepic porcepic = new Porcepic();
        int vieAvant = attaquant.getVie();
        if (porcepic.subirPiquesPointues()) {
            attaquant.recevoirDegats(1);
        }
        assertEquals(vieAvant - 1, attaquant.getVie());
    }

    // ===== PUANT (Punaise) =====

    @Test
    public void testPunaiseAppliquerPuant() {
        Punaise punaise = new Punaise();
        assertTrue(punaise.appliquerPuant());
    }

    @Test
    public void testPunaiseReduitAttaqueCarteEnFace() {
        Loup loup = new Loup();
        int attaqueAvant = loup.getPuissanceAttaque();
        loup.subirEffetPuant();
        int attaqueAttendue = attaqueAvant - 1;
        assertEquals(attaqueAttendue, loup.getPuissanceAttaque());

    }

    @Test
    public void testAutreCarteNAppliquesPasPuant() {
        Ecureuil ecureuil = new Ecureuil();
        assertFalse(ecureuil.appliquerPuant());
    }
}