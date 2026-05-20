package cartes.animaux;

public class Animal extends Carte{
    Integer _attaque;
    Integer _sang;
    Integer _os;
    Boolean _volant;

     public Animal (Integer attaque, Integer sang, Integer os, Boolean volant) {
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

    public attaquer(Carte cible) {
         Integer nouvelleVie = cible.getVie - _attaque;
         cible.setVie(nouvelleVie);
    }
}
