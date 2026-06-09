package game.players;

import cartes.animaux.*;
import game.Plateau;

public class Adversaire extends Joueur {

    public Adversaire() {
        super();
        initialiserPiocheAdversaire();
    }

    private void initialiserPiocheAdversaire() {
        // toujours les mêmes cartes dans le même ordre
        getPioche().ajouterCarte(new Hermine());
        getPioche().ajouterCarte(new Louveteau());
        getPioche().ajouterCarte(new Ecureuil());
        getPioche().ajouterCarte(new Corbeau());
        getPioche().ajouterCarte(new Hermine());
        getPioche().ajouterCarte(new Ecureuil());
        getPioche().ajouterCarte(new Grizzly());
        getPioche().ajouterCarte(new Corbeau());
        getPioche().ajouterCarte(new Hermine());
        getPioche().ajouterCarte(new Loup());
    }

    /**
     * L'adversaire joue son tour :
     * - pioche une carte
     * - place ses cartes dans l'ordre des positions disponibles
     * - annonce ses prochaines cartes
     */
    public void jouerTour(Plateau plateau) {
        // Piocher
        piocher();

        // Placer les cartes dans l'ordre des positions libres
        for (int i = 0; i < Plateau.NB_EMPLACEMENTS; i++) {
            if (plateau.emplacementLibreAdversaire(i) && getMain().getNombreCartes() > 0) {
                plateau.placerCarteAdversaire(getMain().getCarte(0), i);
                getMain().retirerCarte(getMain().getCarte(0));
            }
        }
    }


    public void annoncerProchainTour(Plateau plateau) {
        // Efface les annonces précédentes
        for (int i = 0; i < Plateau.NB_EMPLACEMENTS; i++) {
            plateau.placerCarteAnnonce(null, i);
        }
        // Annonce les cartes disponibles dans la main
        for (int i = 0; i < Plateau.NB_EMPLACEMENTS && i < getMain().getNombreCartes(); i++) {
            plateau.placerCarteAnnonce(getMain().getCarte(i), i);
        }
    }
}