package game;

import cartes.animaux.*;
import game.affichage.DeroulePartie;
import game.players.Adversaire;
import game.players.Joueur;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Jeu {

    private int _partiesGagnees;
    private Joueur _joueur;
    private Adversaire _adversaire;
    private DeroulePartie _affichage;
    private Scanner _scanner;

    public Jeu() {
        _joueur = new Joueur();
        _adversaire = new Adversaire();
        _affichage = new DeroulePartie();
        _scanner = new Scanner(System.in);
        _partiesGagnees = 0;
    }

    public int getPartiesGagnees() {
        return _partiesGagnees;
    }

    public void lancerJeu() {
        System.out.println("Bienvenue dans Inscryption !");
        System.out.println("Le premier qui atteint 5 points remporte la partie.");
        System.out.println("Gagnez 3 parties pour gagner le jeu.\n");

        int numeroPartie = 1;
        int partiesJoueur = 0;
        int partiesAdversaire = 0;

        while (partiesJoueur < 3 && partiesAdversaire < 3) {
            System.out.println("=== Partie " + numeroPartie + " ===\n");

            Partie partie = new Partie(_joueur, _adversaire);
            boolean joueurGagne = jouerPartie(partie, numeroPartie);

            if (joueurGagne) {
                partiesJoueur++;
                System.out.println("Vous remportez la partie " + numeroPartie + " ! ("
                        + partiesJoueur + "/3)\n");
            } else {
                partiesAdversaire++;
                System.out.println("Vous perdez la partie " + numeroPartie + "... ("
                        + partiesAdversaire + " défaite(s))\n");
            }

            // Fin de la 2ème partie : choix d'une nouvelle carte
            if (numeroPartie == 2) {
                proposerNouvelleCarteEtSacrifice(partie);
            }

            numeroPartie++;

            // Réinitialiser les pioches pour la prochaine partie
            if (partiesJoueur < 3 && partiesAdversaire < 3) {
                _adversaire = new Adversaire();
            }
        }

        // Résultat final
        if (partiesJoueur >= 3) {
            System.out.println("=== VICTOIRE ! Vous avez gagné le jeu ! ===");
        } else {
            System.out.println("=== DÉFAITE... Vous avez perdu le jeu. ===");
        }
    }

    //erturn true si le joueur gagne
    private boolean jouerPartie(Partie partie, int numeroPartie) {
        _joueur.reinitialiser();
        _adversaire.reinitialiser();
        partie.demarrerPartie();
        int numeroTour = 1;

        while (!partie.partieFinie()) {
            System.out.println("--- Tour " + numeroTour + " ---");

            // L'adversaire annonce ses prochaines cartes
            _adversaire.annoncerProchainTour(partie.getPlateau());

            // Tour du joueur
            _affichage.jouerTour(partie);

            // Tour de l'adversaire
            if (!partie.partieFinie()) {
                System.out.println("\n--- Tour de l'adversaire ---");
                _adversaire.jouerTour(partie.getPlateau());
                System.out.println(partie.attaquer(
                        partie.getPlateau().get_ligneAdversaire(),
                        partie.getPlateau().get_ligneJoueur(),
                        false  // ← ajouter ça
                ));
                System.out.println("Score après le tour adverse : " + partie.getBalanceScore());
            }

            numeroTour++;
        }

        return partie.verifierVictoire();
    }

    //proposition des 2 carte elan vipere ou porc epic au 2eme tour

    private void proposerNouvelleCarteEtSacrifice(Partie partie) {
        System.out.println("\n=== Fin de la 2ème partie : choisissez une nouvelle carte ===");

        // Générer 2 cartes aléatoires parmi les 3 disponibles
        List<Animal> cartesDisponibles = new ArrayList<>();
        cartesDisponibles.add(new Elan());
        cartesDisponibles.add(new Vipere());
        cartesDisponibles.add(new Porcepic());

        Random random = new Random();
        int index1 = random.nextInt(cartesDisponibles.size());
        int index2;
        do {
            index2 = random.nextInt(cartesDisponibles.size());
        } while (index2 == index1);

        Animal carte1 = cartesDisponibles.get(index1);
        Animal carte2 = cartesDisponibles.get(index2);

        System.out.println("Carte 1 : " + carte1.getNom()
                + " | PV: " + carte1.getVie()
                + " | Att: " + carte1.getPuissanceAttaque()
                + " | Sang: " + carte1.getSang()
                + " | Os: " + carte1.getOs());
        System.out.println("Carte 2 : " + carte2.getNom()
                + " | PV: " + carte2.getVie()
                + " | Att: " + carte2.getPuissanceAttaque()
                + " | Sang: " + carte2.getSang()
                + " | Os: " + carte2.getOs());

        // Choix du joueur
        int choix = 0;
        while (choix != 1 && choix != 2) {
            System.out.print("Votre choix (1 ou 2) : ");
            String saisie = _scanner.nextLine().trim();
            try {
                choix = Integer.parseInt(saisie);
                if (choix != 1 && choix != 2) {
                    System.out.println("Erreur : entrez 1 ou 2.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erreur : '" + saisie + "' n'est pas valide, entrez 1 ou 2.");
            }
        }

        Animal carteChoisie = (choix == 1) ? carte1 : carte2;
        _joueur.getPioche().ajouterCarte(carteChoisie);
        System.out.println(carteChoisie.getNom() + " ajouté à votre pioche !");
    }
}