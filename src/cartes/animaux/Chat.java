package cartes.animaux;

import cartes.Pouvoir;
import game.Plateau;

public class Chat extends Animal implements Pouvoir {

    public Chat() {
        super("Chat", 1, 0, 1, 0, false);
    }

    @Override
    public void activerPouvoir(Plateau plateau, int position, boolean estCoteJoueur) {
        if (estCoteJoueur) {
            plateau.placerCarteJoueur(this, position);
        } else {
            plateau.placerCarteAdversaire(this, position);
        }
    }

    @Override
    public String getNomPouvoir() {
        return "Nombreuses Vies";
    }

    @Override
    public String toString() {
        return super.toString() + " | Pouvoir: " + getNomPouvoir();
    }

    @Override
    public boolean appliquerNombreusesVies() {
        return true;
    }
}