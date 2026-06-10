package cartes.animaux;

import cartes.Carte;
import cartes.Pouvoir;
import game.Plateau;

public class Vipere extends Animal implements Pouvoir {

    public Vipere() {
        super("Vipere", 1, 1, 2, 0, false);
    }

    @Override
    public void activerPouvoir(Plateau plateau, int position, boolean estCoteJoueur) {
        Carte cible;
        if (estCoteJoueur) {
            cible = plateau.getCarteAdversaire(position);
        } else {
            cible = plateau.getCarteJoueur(position);
        }
        if (cible != null) {
            cible.subirContactMortel();
        }
    }

    @Override
    public String getNomPouvoir() {
        return "Contact Mortel";
    }

    @Override
    public String toString() {
        return super.toString() + " | Pouvoir: " + getNomPouvoir();

    }
    @Override
    public boolean appliquerContactMortel() {
        return true;
    }

}
