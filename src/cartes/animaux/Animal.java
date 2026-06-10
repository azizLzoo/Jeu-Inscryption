package cartes.animaux;

import cartes.Carte;

public class Animal extends Carte{
    private Integer _attaque;
    private Integer _sang;
    private Integer _os;
    private Boolean _volant;

     public Animal (String nom, Integer vie, Integer attaque, Integer sang, Integer os, Boolean volant) {
        super(nom, vie);
        _attaque = attaque;
        _sang = sang;
        _os = os;
        _volant = volant;
     }
    @Override
    public int getPuissanceAttaque() {
        return _attaque;
    }

    @Override
    public int getSacrifice() {
         return _sang;
    }
    public int getSang() {
        return _sang;
    }

    @Override
    public Integer getOs() {
        return _os;
    }

    @Override
    public boolean estVolant() {return _volant;}

    public void attaquer(Carte cible) {
        cible.recevoirDegats(_attaque);
    }

    @Override
    public void subirEffetPuant() {
        _attaque -= 1;
        if (_attaque < 0) {
            _attaque = 0;
        }
    }

    public void reduireAttaque(int montant) {
        _attaque -= montant;
        if (_attaque < 0) {
            _attaque = 0;
        }
    }
    @Override
    public void subirContactMortel() {
        setVie(0);
    }
}
