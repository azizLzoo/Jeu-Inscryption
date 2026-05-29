import game.players.*;
import game.*;

public class Main {
    public static void main(String[] args) {

        // Création des objets
        Plateau plateau = new Plateau();
        Joueur joueur = new Joueur();

        System.out.println("=== Partie 1 ===\n");

        // Piocher 4 cartes de départ
        System.out.println("=== Pioche 4 cartes ===");
        joueur.piocher();
        joueur.piocher();
        joueur.piocher();
        joueur.piocher();

        // Afficher la main
        System.out.println("\n=== Main du joueur ===");
        System.out.println(joueur.afficherMain());

        // Afficher la pioche
        joueur.getPioche().afficherPioche();

        // Afficher le plateau vide
        System.out.println("\n=== Plateau ===");
        plateau.afficherPlateau();

        // Placer la carte 0 en position 0
        System.out.println("\n=== Placement carte 0 en position 0 ===");
        joueur.placerCarte(joueur.getCarte(0), 0, plateau);

        // Afficher le plateau après placement
        System.out.println("\n=== Plateau après placement ===");
        plateau.afficherPlateau();

        // Afficher la main après placement
        System.out.println("\n=== Main après placement ===");
        joueur.afficherMain();
    }
}
