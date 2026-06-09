package game.affichage;

import cartes.Carte;
import game.Partie;
import java.util.Optional;
import game.Plateau;
import game.players.Joueur;

import java.util.Scanner;

public class DeroulePartie {

    private Scanner scanner = new Scanner(System.in);

    public void jouerTour(Partie partie) {
        Joueur joueur = partie.getJoueur();
        Plateau plateau = partie.getPlateau();

        // Pioche automatique d'une carte en début de tour
        joueur.piocher();

        boolean tourTermine = false;
        while (!tourTermine) {
            // Affichage de l'état du jeu
            afficherEtat(partie);

            System.out.print("$ ");
            String saisie = scanner.nextLine().trim();
            String[] mots = saisie.split(" ");
            String commande = mots[0].toLowerCase();

            switch (commande) {
                case "fin":
                    tourTermine = true;
                    break;

                case "piocher":
                    Optional<Carte> carte = joueur.piocher();
                    if (carte.isEmpty()) {
                        System.out.println("Erreur : la pioche est vide !");
                    } else {
                        System.out.println("Vous piochez : " + carte.get().getNom());
                    }
                    break;

                case "placer":
                    if (mots.length < 3) {
                        System.out.println("Erreur : format attendu -> placer <numero carte> <position>");
                        System.out.println("Exemple : placer 2 B1");
                        break;
                    }
                    traiterPlacement(mots[1], mots[2], partie);
                    break;

                default:
                    System.out.println("Commande inconnue : '" + saisie + "'");
                    System.out.println("Commandes disponibles : fin | piocher | placer <numero carte> <position>");
                    break;
            }
        }

        // Attaque en fin de tour
        System.out.println("\n--- Attaque du joueur ---");
        partie.attaquer(plateau.get_ligneJoueur(), plateau.get_ligneAdversaire());
    }

    /**
     * Traite la commande "placer <numeroCarte> <position>".
     * Position attendue : A1-A4 (adversaire) ou B1-B4 (joueur).
     */
    private void traiterPlacement(String numeroStr, String positionStr, Partie partie) {
        Joueur joueur = partie.getJoueur();
        Plateau plateau = partie.getPlateau();

        // Vérifier que le numéro de carte est un entier
        int numeroCarte;
        try {
            numeroCarte = Integer.parseInt(numeroStr);
        } catch (NumberFormatException e) {
            System.out.println("Erreur : '" + numeroStr + "' n'est pas un numéro valide.");
            return;
        }

        // Vérifier que la carte existe dans la main
        if (numeroCarte < 1 || numeroCarte > joueur.getMain().getNombreCartes()) {
            System.out.println("Erreur : numéro de carte invalide. Vous avez "
                    + joueur.getMain().getNombreCartes() + " carte(s) en main.");
            return;
        }

        // Convertir la position (B1 → index 0, B2 → index 1, etc.)
        int index = convertirPosition(positionStr);
        if (index == -1) {
            System.out.println("Erreur : position invalide. Format attendu : B1, B2, B3 ou B4.");
            return;
        }

        // Placer la carte
        Carte carte = joueur.getCarte(numeroCarte - 1);
        try {
            String resultat = partie.placerCarte(carte, index, plateau);
            if (!resultat.isEmpty()) System.out.println(resultat);
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    /**
     * Convertit une position textuelle (B1-B4) en index (0-3).
     * Retourne -1 si invalide.
     */
    private int convertirPosition(String pos) {
        if (pos == null || pos.length() != 2) return -1;
        char ligne = Character.toUpperCase(pos.charAt(0));
        char col   = pos.charAt(1);
        if (ligne != 'B') {
            System.out.println("Erreur : vous ne pouvez placer des cartes que sur la ligne B.");
            return -1;
        }
        if (col < '1' || col > '4') return -1;
        return col - '1'; // '1' → 0, '2' → 1, etc.
    }

    /**
     * Affiche l'état complet du jeu : plateau, main, pioche, actions possibles.
     */
    private void afficherEtat(Partie partie) {
        System.out.println("\n");
        partie.getPlateau().afficherPlateau();
        System.out.println("Score : " + partie.getJoueur().getScore());
        System.out.println("\nVotre main :");
        System.out.println(partie.getJoueur().afficherMain());
        System.out.println(partie.getJoueur().getPioche().toString());
        System.out.println("\nActions possibles :");
        System.out.println("  [fin] Terminer votre tour");
        System.out.println("  [piocher] Piocher une carte");
        System.out.println("  [placer <numero carte> <position>] Placer une carte sur le plateau");
        System.out.println("  Exemple : placer 2 B1");
    }

    /**
     * Gère les sacrifices demandés lors du placement d'une carte avec coût en sang.
     */
    public void demanderSacrifice(int coutSang, Plateau plateau, Joueur joueur) {
        System.out.println("Choisissez " + coutSang + " créature(s) à sacrifier :");
        plateau.afficherPlateau();
        int sacrificesEffectues = 0;
        while (sacrificesEffectues < coutSang) {
            System.out.print("Position de la créature à sacrifier (B1-B4) : ");
            String saisie = scanner.nextLine().trim();
            int pos = convertirPosition(saisie);
            if (pos == -1) {
                System.out.println("Position invalide, réessayez.");
                continue;
            }
            Carte cible = plateau.getCarteJoueur(pos);
            if (cible == null) {
                System.out.println("Aucune créature à cette position, réessayez.");
                continue;
            }
            plateau.retirerCarteJoueur(pos);
            joueur.gagnerOs(1);
            System.out.println(cible.getNom() + " sacrifié ! +1 os.");
            sacrificesEffectues++;
        }
    }
}