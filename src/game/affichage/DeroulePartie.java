package game.affichage;

import cartes.Carte;
import cartes.Pouvoir;
import game.Partie;
import java.util.Optional;
import game.Plateau;
import game.players.Joueur;

import java.util.Scanner;

public class DeroulePartie {

    private Scanner _scanner = new Scanner(System.in);

    public void jouerTour(Partie partie) {
        Joueur joueur = partie.getJoueur();
        Plateau plateau = partie.getPlateau();
        int nbPioche = 0;

        boolean tourTermine = false;
        while (!tourTermine) {
            afficherEtat(partie);
            System.out.print("$ ");
            String saisie = _scanner.nextLine().trim();
            String[] mots = saisie.split(" ");
            String commande = mots[0].toLowerCase();

            switch (commande) {
                case "fin":
                    tourTermine = true;
                    break;

                case "piocher":
                    if (nbPioche < 1) {
                        Optional<Carte> carte = joueur.piocher();
                        if (carte.isEmpty()) {
                            System.out.println("Erreur : la pioche est vide !");
                        } else {
                            System.out.println("Vous piochez : " + carte.get().getNom());
                            nbPioche++;
                        }
                    } else {
                        System.out.println("Erreur : vous ne pouvez piocher qu'une seule fois par tour !");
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
        System.out.println(partie.attaquer(plateau.get_ligneJoueur(), plateau.get_ligneAdversaire(), true));
    }

    private void traiterPlacement(String numeroStr, String positionStr, Partie partie) {
        Joueur joueur = partie.getJoueur();
        Plateau plateau = partie.getPlateau();

        int numeroCarte;
        try {
            numeroCarte = Integer.parseInt(numeroStr);
        } catch (NumberFormatException e) {
            System.out.println("Erreur : '" + numeroStr + "' n'est pas un numéro valide.");
            return;
        }

        if (numeroCarte < 1 || numeroCarte > joueur.getMain().getNombreCartes()) {
            System.out.println("Erreur : numéro de carte invalide. Vous avez "
                    + joueur.getMain().getNombreCartes() + " carte(s) en main.");
            return;
        }

        int index = convertirPosition(positionStr);
        if (index == -1) {
            System.out.println("Erreur : position invalide. Format attendu : B1, B2, B3 ou B4.");
            return;
        }

        Carte carte = joueur.getCarte(numeroCarte - 1);

        if (!plateau.emplacementLibreJoueur(index)) {
            int coutSang = carte.getSang();
            if (coutSang == 0) {
                System.out.println("Erreur : emplacement occupé. Choisissez une autre position.");
                return;
            }
            System.out.println("Emplacement occupé ! Voulez-vous sacrifier la carte en B"
                    + (index + 1) + " pour la remplacer ? (oui/non)");
            String reponse = _scanner.nextLine().trim().toLowerCase();
            if (!reponse.equals("oui")) {
                System.out.println("Placement annulé.");
                return;
            }
            Carte sacrifiee = plateau.getCarteJoueur(index);

            // Nombreuses Vies : le Chat reste sur le plateau
            if (sacrifiee.appliquerNombreusesVies()) {
                ((Pouvoir) sacrifiee).activerPouvoir(plateau, index, true);
                System.out.println(sacrifiee.getNom() + " a Nombreuses Vies, il reste sur le plateau !");
            } else {
                plateau.retirerCarteJoueur(index);
            }
            joueur.gagnerOs(1);
            System.out.println(sacrifiee.getNom() + " sacrifié ! +1 os.");
        }

        try {
            String resultat = partie.placerCarte(carte, index, plateau);
            if (!resultat.isEmpty()) System.out.println(resultat);
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private int convertirPosition(String pos) {
        if (pos == null || pos.length() != 2) return -1;
        char ligne = Character.toUpperCase(pos.charAt(0));
        char col = pos.charAt(1);
        if (ligne != 'B') {
            System.out.println("Erreur : vous ne pouvez placer des cartes que sur la ligne B.");
            return -1;
        }
        if (col < '1' || col > '4') return -1;
        return col - '1';
    }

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

    public void demanderSacrifice(int coutSang, Plateau plateau, Joueur joueur) {
        System.out.println("Choisissez " + coutSang + " créature(s) à sacrifier :");
        plateau.afficherPlateau();
        int sacrificesEffectues = 0;
        while (sacrificesEffectues < coutSang) {
            System.out.print("Position de la créature à sacrifier (B1-B4) : ");
            String saisie = _scanner.nextLine().trim();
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

            // Nombreuses Vies : le Chat reste sur le plateau
            if (cible.appliquerNombreusesVies()) {
                ((Pouvoir) cible).activerPouvoir(plateau, pos, true);
                System.out.println(cible.getNom() + " a Nombreuses Vies, il reste sur le plateau !");
            } else {
                plateau.retirerCarteJoueur(pos);
            }

            joueur.gagnerOs(1);
            System.out.println(cible.getNom() + " sacrifié ! +1 os.");
            sacrificesEffectues++;
        }
    }
}