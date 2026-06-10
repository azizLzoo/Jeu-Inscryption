package cartes.animaux;

import cartes.Pouvoir;
import game.Plateau;

public class Louveteau extends Animal implements Pouvoir {

    private int _tourSurPlateau;

    public Louveteau() {
        super("Louveteau", 1, 1, 1, 0, false);
        _tourSurPlateau = 0;
    }

    @Override
    public void activerPouvoir(Plateau plateau, int position, boolean estCoteJoueur) {
        _tourSurPlateau++;
        if (_tourSurPlateau >= 2) {
            Loup loup = new Loup();
            if (estCoteJoueur) {
                plateau.retirerCarteJoueur(position);
                plateau.placerCarteJoueur(loup, position);
            } else {
                plateau.retirerCarteAdversaire(position);
                plateau.placerCarteAdversaire(loup, position);
            }
        }
    }

    @Override
    public String getNomPouvoir() {
        return "Croissance";
    }

    @Override
    public String toString() {
        return super.toString() + " | Pouvoir: " + getNomPouvoir();
    }

    @Override
    public boolean appliquerCroissance() {
        return true;
    }
}
