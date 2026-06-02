package game.players;
import cartes.Carte;
import game.Plateau;
import java.util.Scanner;
import cartes.animaux.Animal;

public class Joueur {
    private Integer _compteurOs;
    private Integer _score;
    private Deck _main;
    private Pioche _pioche;


    public Joueur() {
        this._compteurOs = 0;
        this._main = new Deck();
        this._pioche = new Pioche();
        _pioche.initialiserPiocheDeDepart();
        this._score = 0;
    }

    public int getScore() {
        return _score;
    }

    public Pioche getPioche() {return _pioche;}

    public Deck getMain() {return _main;}
    public Carte getCarte(Integer index) {
        return _main.getCarte(index);
    }
    public Carte piocher() {
        Carte carteTire = _pioche.tirerCarte();
        _main.ajouterCarte(carteTire);
        return carteTire;
    }

    public String afficherMain() {
        String main ="";
        for(int i=0; i<_main.getDeck().size(); i++) {
            main += "Carte " + (i+1) + " : " + getCarte(i).getNom() + System.lineSeparator();
        }
        return main;
    }




    public void gagnerOs(int quantite) {
        _compteurOs += quantite;
        System.out.println("Os totaux : " + _compteurOs);
    }

    public int getCompteurOs() {
        return _compteurOs;
    }
}
