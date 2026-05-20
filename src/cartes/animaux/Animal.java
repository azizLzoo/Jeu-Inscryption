package cartes.animaux;

import cartes.Carte;

public class Animal extends Carte{
    Integer _attaque;
    Integer _sang;
    Integer _os;
    Boolean _volant;

     public Animal (String nom, Integer vie, Integer attaque, Integer sang, Integer os, Boolean volant) {
        super(nom, vie);
        _attaque = attaque;
        _sang = sang;
        _os = os;
        _volant = volant;
     }

    public int getAttaque() {
        return _attaque;
    }

    public int getSang() {
        return _sang;
    }

    public int getOs() {
        return _os;
    }

    public boolean isVolant() {
        return _volant;
    }

    public void attaquer(Carte cible) {
        cible.recevoirDegats(_attaque);
    }
}
