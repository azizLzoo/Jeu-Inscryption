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

    @Test
    public void testAttaqueLigneComplete() {
        //On crée la partie et le plateau
        Joueur joueur = new Joueur();
        Adversaire adversaire = new Adversaire();
        Partie partie = new Partie(joueur, adversaire);
        Plateau plateau = partie.getPlateau();

        // Case 0 : Un Loup (3 ATK) face à une case VIDE -> Doit donner +3 points
        Loup loup0 = new Loup();
        plateau.placerCarteJoueur(loup0, 0);

        // Case 1 : Un autre Loup (3 ATK) face à un Écureuil (1 PV) -> Doit infliger des dégâts et le tuer
        Loup loup1 = new Loup();
        Ecureuil ecureuil1 = new Ecureuil();
        plateau.placerCarteJoueur(loup1, 1);
        plateau.placerCarteAdversaire(ecureuil1, 1);

        //On lance l'attaque de toute la ligne en une seule fois
        String journal = partie.attaquer(plateau.get_ligneJoueur(), plateau.get_ligneAdversaire(), true);

        // Assert 1 : Vérification des scores (Seul le slot 0 a touché le joueur adverse directement)
        assertEquals(3, joueur.getScore());

        // Assert 2 : Vérification du combat case 1 (L'écureuil doit être mort et la case nettoyée)
        assertTrue(ecureuil1.estMorte());
        assertNull(plateau.getCarteAdversaire(1));

        // Assert 3 : Vérification que la chaîne de caractères renvoyée contient les bonnes phrases
        assertTrue(journal.contains("Vous infligez 3 à l'adversaire"));
        assertTrue(journal.contains("Vous infligez 3 à Ecureuil"));
    }

    @Test
    public void testAttaqueAdversaireScoreNegatif() {
        // Le joueur commence avec un score de 0
        Joueur joueur = new Joueur();
        Adversaire adversaire = new Adversaire();
        Partie partie = new Partie(joueur, adversaire);
        Plateau plateau = partie.getPlateau();

        // On place un Loup (3 ATK) sur la ligne de l'adversaire
        Loup loupAdverse = new Loup();
        plateau.placerCarteAdversaire(loupAdverse, 0);

        // Act : L'adversaire attaque (estJoueur = false), la case du joueur est vide
        String journal = partie.attaquer(plateau.get_ligneAdversaire(), plateau.get_ligneJoueur(), false);

        // Assert 1 : Le score doit être de -3 (0 - 3)
        assertEquals(-3, joueur.getScore());

        // Assert 2 : On vérifie aussi que le journal de combat affiche le bon message
        assertTrue(journal.contains("L'adversaire inflige 3 directement !"));
    }
}