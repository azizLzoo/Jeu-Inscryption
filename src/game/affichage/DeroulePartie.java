package game.affichage;

import cartes.Carte;
import game.Plateau;
import game.players.Joueur;

import java.util.Scanner;

public class DeroulePartie {

    public DeroulePartie() {}
    public void demanderSacrifice(int coutSang, Plateau plateau, Joueur joueur) {
        System.out.println("Choisissez " + coutSang + " créature(s) à sacrifier :");
        plateau.afficherPlateau();

        int sacrificesEffectues = 0;
        Scanner scanner = new Scanner(System.in);

        while (sacrificesEffectues < coutSang) {
            System.out.print("Position de la créature à sacrifier (0-3) : ");
            int pos = scanner.nextInt();

            if (pos < 0 || pos >= Plateau.NB_EMPLACEMENTS) {
                System.out.println("Position invalide.");
                continue;
            }

            Carte cible = plateau.getCarteJoueur(pos);
            if (cible == null) {
                System.out.println("Aucune créature à cette position.");
                continue;
            }

            // Sacrifice : on retire la carte et on gagne 1 os
            plateau.retirerCarteJoueur(pos);
            joueur.gagnerOs(1);
            System.out.println(cible.getNom() + " sacrifié ! +1 os.");
            sacrificesEffectues++;
        }
    }
}
