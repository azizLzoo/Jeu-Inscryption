package game;

import cartes.Carte;
import cartes.animaux.Animal;
import game.players.Joueur;
import game.players.Adversaire;
import game.players.*;

import java.util.Scanner;

public class Partie {
    private Integer _score;
    private Joueur _joueur;
    private Adversaire _adversaire;
    private Plateau _plateau;


    public Partie(Joueur joueur, Adversaire adversaire) {
        this._joueur = joueur;
        this._adversaire = adversaire;
        this._plateau = new Plateau();
        this._score = 0;
    }
    public int getBalanceScore() {
        return _score;
    }

    public Joueur getJoueur() {
        return _joueur;
    }

    public Adversaire getAdversaire() {
        return _adversaire;
    }

    public Plateau getPlateau() {
        return _plateau;
    }

    public void demarrerPartie() {
       Pioche deck = _joueur.getPioche();
    }

    public String placerCarte(Carte carte, Integer position, Plateau plateau) throws Exception{
        String txt = "";
        if (!plateau.emplacementLibreJoueur(position)) {
            throw new Exception("Emplacement occupé ! Choisissez une autre position.");
        }
        Deck main = _joueur.getMain();
        Integer compteurOs = _joueur.getCompteurOs();
        if (!(carte instanceof Animal)) {
            plateau.placerCarteJoueur(carte, position);
            main.retirerCarte(carte);
            return txt;
        }

        Animal animal = (Animal) carte;
        int coutSang = animal.getSang();
        int coutOs   = animal.getOs();

        if (coutOs > 0) {
            if (compteurOs < coutOs) {
                throw new Exception("Pas assez d'os ! (besoin : " + coutOs + ", dispo : " + compteurOs + ")");

            }
            compteurOs -= coutOs;
            txt+="Vous dépensez " + coutOs + " os. Os restants : " + compteurOs.toString() + "\n";
        }

        if (coutSang > 0) {
            if (!demanderSacrifices(coutSang, plateau)) {
                if (coutOs > 0) {
                    compteurOs += coutOs;
                    throw new Exception("Action annulée, sacrifices insuffisants. Os remboursés : " + compteurOs);
                }
                throw new Exception("Action annulée, sacrifices insuffisants.") ;
            }
        }


        plateau.placerCarteJoueur(carte, position);
        main.retirerCarte(carte);
        txt+= carte.getNom() + " placé en position " + position + ".\n";
        return txt;
    }

    private void attaquer(Carte[] ligneAttaquant, Carte[] ligneCible) {
        for (int i = 0; i < Plateau.NB_EMPLACEMENTS; i++) {
            Carte carte = ligneAttaquant[i];
            if (carte != null) {
                int degat = carte.getPuissanceAttaque();
                if (carte.estVolant() || ligneCible[i] == null) {
                    _joueur.gagnerPoint(degat);
                } else {
                    ligneCible[i].recevoirDegats(degat);
                }
            }
        }
        _plateau.nettoyerMortes();
    }

    private boolean demanderSacrifices(int coutSang, Plateau plateau) {
        // Compter les cartes disponibles sur le plateau pour sacrifice
        int cartesDisponibles = 0;
        for (int i = 0; i < Plateau.NB_EMPLACEMENTS; i++) {
            if (plateau.getCarteJoueur(i) != null) cartesDisponibles++;
        }

        if (cartesDisponibles < coutSang) {
            return false;
        }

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
            _joueur.gagnerOs(1);
            System.out.println(cible.getNom() + " sacrifié ! +1 os.");
            sacrificesEffectues++;
        }

        return true;
    }

    public boolean verifierVictoire() {
        if(_joueur.getScore() >= 5) {
            return true;
        }
        return false;
    }

    public boolean partieFinie() {
        if(verifierVictoire() == true) {
            return true;
        }
        if(_joueur.getScore() == -5) {
            return true;
        }
        return false;
    }
}
