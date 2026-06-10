package game.players;

import cartes.animaux.*;
import cartes.Carte;
import game.Plateau;

public class Adversaire extends Joueur {

    public Adversaire() {
        super();
        initialiserPiocheAdversaire();
    }

    private void initialiserPiocheAdversaire() {
        getPioche().ajouterCarte(new Hermine());
        getPioche().ajouterCarte(new Ecureuil());
        getPioche().ajouterCarte(new Louveteau());
        getPioche().ajouterCarte(new Ecureuil());
        getPioche().ajouterCarte(new Hermine());
        getPioche().ajouterCarte(new Ecureuil());
        getPioche().ajouterCarte(new Grizzly());
        getPioche().ajouterCarte(new Corbeau());
        getPioche().ajouterCarte(new Hermine());
        getPioche().ajouterCarte(new Loup());
    }

    @Override
    public void reinitialiser() {
        super.reinitialiser();
        initialiserPiocheAdversaire();
    }

    public void jouerTour(Plateau plateau) {
        piocher();
        placerCartesStrategiquement(plateau);
    }

    private void placerCartesStrategiquement(Plateau plateau) {
        for (int i = 0; i < getMain().getNombreCartes(); i++) {
            Carte carte = getMain().getCarte(i);
            int meilleurePosition = trouverMeilleurePosition(carte, plateau);
            if (meilleurePosition != -1) {
                plateau.placerCarteAdversaire(carte, meilleurePosition);
                getMain().retirerCarte(carte);
                i--;
            }
        }
    }

    private int trouverMeilleurePosition(Carte carte, Plateau plateau) {
        // Priorité 1 : placer en face d'une carte joueur pour bloquer
        for (int i = 0; i < Plateau.NB_EMPLACEMENTS; i++) {
            if (plateau.emplacementLibreAdversaire(i)
                    && plateau.getCarteJoueur(i) != null) {
                return i;
            }
        }
        // Priorité 2 : placer sur un emplacement libre face à un vide
        // pour attaquer directement le score
        for (int i = 0; i < Plateau.NB_EMPLACEMENTS; i++) {
            if (plateau.emplacementLibreAdversaire(i)) {
                return i;
            }
        }
        return -1;
    }

    public void annoncerProchainTour(Plateau plateau) {
        for (int i = 0; i < Plateau.NB_EMPLACEMENTS; i++) {
            plateau.placerCarteAnnonce(null, i);
        }
        for (int i = 0; i < Plateau.NB_EMPLACEMENTS && i < getMain().getNombreCartes(); i++) {
            plateau.placerCarteAnnonce(getMain().getCarte(i), i);
        }
    }
}