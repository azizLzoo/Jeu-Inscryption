package cartes.animaux;


import cartes.Pouvoir;
import game.Plateau;

public class Elan extends Animal implements Pouvoir {

    public Elan() {
        super("Elan", 4, 2, 2, 0, false);
    }

    @Override
    public void activerPouvoir(Plateau plateau, int position, boolean estCoteJoueur) {
        int droite = position + 1;
        int gauche = position - 1;

        if (estCoteJoueur) {
            if (droite < Plateau.NB_EMPLACEMENTS && plateau.emplacementLibreJoueur(droite)) {
                plateau.retirerCarteJoueur(position);
                plateau.placerCarteJoueur(this, droite);
            } else if (gauche >= 0 && plateau.emplacementLibreJoueur(gauche)) {
                plateau.retirerCarteJoueur(position);
                plateau.placerCarteJoueur(this, gauche);
            }
        } else {
            if (droite < Plateau.NB_EMPLACEMENTS && plateau.emplacementLibreAdversaire(droite)) {
                plateau.retirerCarteAdversaire(position);
                plateau.placerCarteAdversaire(this, droite);
            } else if (gauche >= 0 && plateau.emplacementLibreAdversaire(gauche)) {
                plateau.retirerCarteAdversaire(position);
                plateau.placerCarteAdversaire(this, gauche);
            }
        }
    }

    @Override
    public String getNomPouvoir() {
        return "Coureur";
    }

    @Override
    public String toString() {
        return super.toString() + " | Pouvoir: " + getNomPouvoir();
    }

    @Override
    public boolean appliquerCoureur() {
        return true;
    }
}
