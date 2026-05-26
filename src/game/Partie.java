package game;

import game.players.Joueur;
import game.players.Adversaire;
import game.players.*;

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
}
