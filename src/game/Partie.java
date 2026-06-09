package game;

import cartes.Carte;
import cartes.animaux.Animal;
import game.affichage.DeroulePartie;
import game.players.Joueur;
import game.players.Adversaire;
import game.players.*;

import java.util.Scanner;

public class Partie {
    private Integer _score;
    private Joueur _joueur;
    private Adversaire _adversaire;
    private Plateau _plateau;
    private DeroulePartie _partieAffichage;


    public Partie(Joueur joueur, Adversaire adversaire) {
        this._joueur = joueur;
        this._adversaire = adversaire;
        this._plateau = new Plateau();
        this._score = 0;
        this._partieAffichage = new DeroulePartie();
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
       Pioche pioche = _joueur.getPioche();
       _joueur.piocher();
       _joueur.piocher();
       _joueur.piocher();
       _joueur.piocher();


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
            if (!sacrificesDispo(coutSang, plateau)) {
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

    public String attaquer(Carte[] ligneAttaquant, Carte[] ligneCible, boolean estJoueur) {
        String str = "";
        for (int i = 0; i < Plateau.NB_EMPLACEMENTS; i++) {
            Carte carte = ligneAttaquant[i];
            if (carte != null) {
                int degat = carte.getPuissanceAttaque();
                if (carte.estVolant() || ligneCible[i] == null) {
                    if (estJoueur) {
                        _joueur.gagnerPoint(degat);
                        str += "Vous infligez " + degat + " à l'adversaire\n";
                    } else {
                        _joueur.gagnerPoint(-degat); // score diminue
                        str += "L'adversaire inflige " + degat + " directement !\n";
                    }
                } else {
                    ligneCible[i].recevoirDegats(degat);
                    str += (estJoueur ? "Vous infligez " : "L'adversaire inflige ")
                            + degat + " à " + ligneCible[i].getNom() + "\n";
                }
            }
        }
        _plateau.nettoyerMortes();
        return str;
    }

    public boolean sacrificesDispo(int coutSang, Plateau plateau) {
        int cartesDisponibles = 0;
        for (int i = 0; i < Plateau.NB_EMPLACEMENTS; i++) {
            if (plateau.getCarteJoueur(i) != null) cartesDisponibles++;
        }
        if (cartesDisponibles < coutSang) {
            return false;
        }
        _partieAffichage.demanderSacrifice(coutSang, plateau, _joueur);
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
