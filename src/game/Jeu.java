package game;
import game.players.*;

public class Jeu {
    private Integer _partieGagnees;
    private Partie partie;

    public Jeu(Joueur joueur, Adversaire adversaire) {
        partie = new Partie(joueur, adversaire);
        _partieGagnees = 0;
    }

    public Integer getPartiesGagnees() { return _partieGagnees; }

    public void setPartieGagnees(Integer nb) { _partieGagnees = nb; }

    public void lancerJeu() {

    }
}