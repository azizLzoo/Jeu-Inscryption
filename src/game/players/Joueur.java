package game.players;

public class Joueur {
    private Integer _compteurOs;
    private Integer _score;
    private Main _main;
    private Pioche _pioche;

    public Joueur() {
        this._compteurOs = 0;
        this._main = new Main();
        this._pioche = new Pioche();
        this._score = new Balance();
    }

    public int getBalanceScore() {
        return _balanceScore;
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
}
