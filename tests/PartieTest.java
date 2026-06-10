import game.*;

import org.junit.Test;
import static org.junit.Assert.*;

import cartes.Carte;
import cartes.animaux.Loup;
import cartes.animaux.Corbeau;
import cartes.animaux.Ecureuil;
import game.players.Joueur;
import game.players.Adversaire;

public class PartieTest {

    @Test
    public void testAttaqueDirecteSurCaseVide() {
        // Arrange : On prépare le jeu localement dans le test
        Joueur joueur = new Joueur();
        Adversaire adversaire = new Adversaire();
        Partie partie = new Partie(joueur, adversaire);
        Plateau plateau = partie.getPlateau();

        Loup loup = new Loup(); // 3 points d'attaque
        plateau.placerCarteJoueur(loup, 0);

        // Act : Le joueur attaque
        partie.attaquer(plateau.get_ligneJoueur(), plateau.get_ligneAdversaire(), true);

        // Assert : On vérifie que le score a bien pris +3
        assertEquals(3, joueur.getScore());
    }

    @Test
    public void testAttaqueSurBloqueurEtNettoyage() {
        // Arrange
        Joueur joueur = new Joueur();
        Adversaire adversaire = new Adversaire();
        Partie partie = new Partie(joueur, adversaire);
        Plateau plateau = partie.getPlateau();

        Loup loup = new Loup(); // 3 ATK
        Ecureuil ecureuil = new Ecureuil(); // 1 PV

        plateau.placerCarteJoueur(loup, 0);
        plateau.placerCarteAdversaire(ecureuil, 0); // Il bloque le loup

        // Act
        partie.attaquer(plateau.get_ligneJoueur(), plateau.get_ligneAdversaire(), true);

        // Assert : L'écureuil doit mourir et être retiré du plateau
        assertTrue(ecureuil.estMorte());
        assertNull(plateau.getCarteAdversaire(0));
    }

    @Test
    public void testPlacerCarteSurCaseOccupeeDoitLeverException() {
        // Arrange
        Joueur joueur = new Joueur();
        Adversaire adversaire = new Adversaire();
        Partie partie = new Partie(joueur, adversaire);
        Plateau plateau = partie.getPlateau();

        Ecureuil e1 = new Ecureuil();
        Ecureuil e2 = new Ecureuil();
        plateau.placerCarteJoueur(e1, 0); // Case 0 occupée

        // Act & Assert
        try {
            partie.placerCarte(e2, 0, plateau);
            fail("Une exception aurait dû être levée car la case est occupée !");
        } catch (Exception e) {
            assertEquals("Emplacement occupé ! Choisissez une autre position.", e.getMessage());
        }
    }
}