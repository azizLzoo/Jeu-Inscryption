package game;

import cartes.Carte;
import cartes.Pouvoir;
import game.affichage.DeroulePartie;
import game.players.Joueur;
import game.players.Adversaire;
import game.players.*;

public class Partie {
    private int _score;
    private Joueur _joueur;
    private Adversaire _adversaire;
    private Plateau _plateau;
    private DeroulePartie _partieAffichage;
    private static final int MAX_TOURS = 20;
    private int _tourActuel;

    public Partie(Joueur joueur, Adversaire adversaire) {
        _joueur = joueur;
        _adversaire = adversaire;
        _plateau = new Plateau();
        _score = 0;
        _tourActuel = 0;
        _partieAffichage = new DeroulePartie();
    }

    public int getBalanceScore() {
        return _score;
    }

    public Joueur getJoueur() {
        return _joueur;
    }

    public Adversaire getAdversaire() {
        return _adversaire;
    }

    public Plateau getPlateau() {
        return _plateau;
    }

    public void demarrerPartie() {
        _joueur.piocher();
        _joueur.piocher();
        _joueur.piocher();
        _joueur.piocher();
    }

    public void activerCroissance() {
        Carte[] ligneJoueur = _plateau.get_ligneJoueur();
        Carte[] ligneAdversaire = _plateau.get_ligneAdversaire();

        for (int i = 0; i < Plateau.NB_EMPLACEMENTS; i++) {
            if (ligneJoueur[i] != null && ligneJoueur[i].appliquerCroissance()) {
                ((Pouvoir) ligneJoueur[i]).activerPouvoir(_plateau, i, true);
            }
            if (ligneAdversaire[i] != null && ligneAdversaire[i].appliquerCroissance()) {
                ((Pouvoir) ligneAdversaire[i]).activerPouvoir(_plateau, i, false);
            }
        }
    }

    public String placerCarte(Carte carte, int position, Plateau plateau) throws Exception {
        return placerCarteAvecSangDejaPage(carte, position, plateau, 0);
    }

    public String placerCarteAvecSangDejaPage(Carte carte, int position, Plateau plateau, int sangDejaPage) throws Exception {
        String txt = "";
        if (!plateau.emplacementLibreJoueur(position)) {
            throw new Exception("Emplacement occupé ! Choisissez une autre position.");
        }
        Deck main = _joueur.getMain();
        int compteurOs = _joueur.getCompteurOs();

        int coutSang = carte.getSang() - sangDejaPage;
        int coutOs = carte.getOs();

        if (coutOs > 0) {
            if (compteurOs < coutOs) {
                throw new Exception("Pas assez d'os ! (besoin : " + coutOs + ", dispo : " + compteurOs + ")");
            }
            _joueur.depenseOs(coutOs);
            txt += "Vous dépensez " + coutOs + " os. Os restants : " + _joueur.getCompteurOs() + "\n";
        }

        if (coutSang > 0) {
            if (!sacrificesDispo(coutSang, plateau)) {
                if (coutOs > 0) {
                    _joueur.gagnerOs(coutOs);
                    throw new Exception("Action annulée, sacrifices insuffisants. Os remboursés : " + _joueur.getCompteurOs());
                }
                throw new Exception("Action annulée, sacrifices insuffisants.");
            }
        }

        plateau.placerCarteJoueur(carte, position);
        main.retirerCarte(carte);
        txt += carte.getNom() + " placé en position " + (position + 1) + ".\n";
        return txt;
    }

    public String attaquer(Carte[] ligneAttaquant, Carte[] ligneCible, boolean estJoueur) {
        String str = "";
        for (int i = 0; i < Plateau.NB_EMPLACEMENTS; i++) {
            Carte carte = ligneAttaquant[i];
            if (carte != null) {
                int degat = carte.getPuissanceAttaque();

                if (carte.estVolant() || ligneCible[i] == null) {
                    if (estJoueur) {
                        _joueur.gagnerPoint(degat);
                        str += "Vous infligez " + degat + " à l'adversaire\n";
                    } else {
                        _joueur.gagnerPoint(-degat);
                        str += "L'adversaire inflige " + degat + " directement !\n";
                    }
                } else {
                    if (ligneCible[i].subirPiquesPointues()) {
                        carte.recevoirDegats(1);
                        str += ligneCible[i].getNom() + " riposte avec Piques Pointues ! 1 dégât à "
                                + carte.getNom() + "\n";
                    }

                    if (ligneCible[i].appliquerPuant()) {
                        carte.subirEffetPuant();
                        str += ligneCible[i].getNom() + " est Puant ! "
                                + carte.getNom() + " perd 1 attaque.\n";
                    }

                    ligneCible[i].recevoirDegats(degat);
                    str += (estJoueur ? "Vous infligez " : "L'adversaire inflige ")
                            + degat + " à " + ligneCible[i].getNom() + "\n";

                    if (carte.appliquerContactMortel()) {
                        ligneCible[i].subirContactMortel();
                        str += carte.getNom() + " applique Contact Mortel ! "
                                + ligneCible[i].getNom() + " meurt instantanément !\n";
                    }
                }

                if (carte.appliquerCoureur()) {
                    ((Pouvoir) carte).activerPouvoir(_plateau, i, estJoueur);
                    str += carte.getNom() + " se déplace après son attaque !\n";
                }
            }
        }
        _plateau.nettoyerMortes();
        return str;
    }

    public boolean sacrificesDispo(int coutSang, Plateau plateau) {
        int cartesDisponibles = 0;
        for (int i = 0; i < Plateau.NB_EMPLACEMENTS; i++) {
            if (plateau.getCarteJoueur(i) != null) cartesDisponibles++;
        }
        if (cartesDisponibles < coutSang) {
            return false;
        }
        _partieAffichage.demanderSacrifice(coutSang, plateau, _joueur);
        return true;
    }

    public boolean verifierVictoire() {
        return _joueur.getScore() >= 5;
    }

    public boolean partieFinie() {
        if (_tourActuel >= MAX_TOURS) {
            return true;
        }
        return verifierVictoire() || _joueur.getScore() <= -5;
    }

    public void incrementerTour() {
        _tourActuel++;
    }

    public int getTourActuel() {
        return _tourActuel;
    }

    @Override
    public String toString() {
        return "Partie | Tour: " + _tourActuel + " | Score: " + _score + "\n" + _plateau.toString();
    }
}