package cartes;

import game.Plateau;


public interface Pouvoir {

    /**
     * Active le pouvoir de la carte.
     * @param plateau le plateau de jeu sur lequel le pouvoir s'applique
     * @param position la position de la carte sur le plateau
     * @param estCoteJoueur true si la carte appartient au joueur, false si adversaire
     */
    void activerPouvoir(Plateau plateau, int position, boolean estCoteJoueur);

    /**
     * Retourne le nom du pouvoir affiché sur la carte.
     */
    String getNomPouvoir();
}
