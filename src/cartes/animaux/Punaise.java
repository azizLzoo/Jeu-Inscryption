package cartes.animaux;

import cartes.Carte;
import cartes.Pouvoir;
import game.Plateau;

public class Punaise extends Animal implements Pouvoir {

    public Punaise() {
        super("Punaise", 2, 1, 0, 2, false);
    }

    @Override
    public void activerPouvoir(Plateau plateau, int position, boolean estCoteJoueur) {
        Carte carteEnFace;
        if (estCoteJoueur) {
            carteEnFace = plateau.getCarteAdversaire(position);
        } else {
            carteEnFace = plateau.getCarteJoueur(position);
        }
        if (carteEnFace != null) {
            carteEnFace.subirEffetPuant();
        }
    }

    @Override
    public String getNomPouvoir() {
        return "Puant";
    }

    @Override
    public String toString() {
        return super.toString() + " | Pouvoir: " + getNomPouvoir();
    }

    public boolean appliquerPuant() {
        return true;
    }
}