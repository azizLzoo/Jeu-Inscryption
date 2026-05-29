package game;

import cartes.Carte;
import cartes.animaux.Animal;

public class Plateau {
    private Carte[] _ligneAdversaire;
    private Carte[] _ligneJoueur;
    private Carte[] _ligneAnnonce;

    public static final int NB_EMPLACEMENTS = 4;

    public Plateau() {
        _ligneAdversaire = new Carte[NB_EMPLACEMENTS];
        _ligneJoueur = new Carte[NB_EMPLACEMENTS];
        _ligneAnnonce = new Carte[NB_EMPLACEMENTS];
    }
    public Carte[] get_ligneAdversaire() {
        return _ligneAdversaire;
    }

    public Carte[] get_ligneJoueur() {
        return _ligneJoueur;
    }

    public Carte getCarteAdversaire(int position){
        return _ligneAdversaire[position];
    }

    public Carte getCarteJoueur(int position) {
        return _ligneJoueur[position];
    }

    public boolean emplacementLibreJoueur(int position) {
        return _ligneJoueur[position] == null;
    }

    public boolean emplacementLibreAdversaire(int position) {
        return _ligneAdversaire[position] == null;
    }

    public void placerCarteJoueur(Carte carte, int position) {
        if (position < 0 || position >= NB_EMPLACEMENTS) {
            System.out.println("Position invalide.");
            return;
        }
        if (!emplacementLibreJoueur(position)) {
            System.out.println("Emplacement déjà occupé.");
            return;
        }
        _ligneJoueur[position] = carte;
    }

    public void placerCarteAdversaire(Carte carte, int position) {
        if (position < 0 || position >= NB_EMPLACEMENTS) {
            System.out.println("Position invalide.");
            return;
        }
        if (!emplacementLibreAdversaire(position)) {
            System.out.println("Emplacement déjà occupé.");
            return;
        }
        _ligneAdversaire[position] = carte;
    }

    public void placerCarteAnnonce(Carte carte, int position) {
        if (position < 0 || position >= NB_EMPLACEMENTS) {
            System.out.println("Position invalide.");
            return;
        }
        _ligneAnnonce[position] = carte;
    }

    public void retirerCarteJoueur(int position) {
        _ligneJoueur[position] = null;
    }

    public void retirerCarteAdversaire(int position) {
        _ligneAdversaire[position] = null;
    }

    public void nettoyerMortes() {
        for (int i = 0; i < NB_EMPLACEMENTS; i++) {
            if (_ligneJoueur[i] != null && _ligneJoueur[i].estMorte()) {
                _ligneJoueur[i] = null;
            }
            if (_ligneAdversaire[i] != null && _ligneAdversaire[i].estMorte()) {
                _ligneAdversaire[i] = null;
            }
        }
    }

    public void afficherPlateau() {
        // Ligne adversaire (haut)
        afficherLigne(_ligneAdversaire, "adversaire");

        // Flèches entre les deux lignes
        System.out.println("        ||              ||              ||              ||");
        System.out.println("        \\/              \\/              \\/              \\/");

        // Ligne joueur (bas) avec score au milieu
        afficherLigne(_ligneJoueur, "joueur");
    }

    private void afficherLigne(Carte[] ligne, String type) {
        // Ligne du haut de chaque carte
        StringBuilder haut = new StringBuilder();
        for (int i = 0; i < NB_EMPLACEMENTS; i++) {
            if (ligne[i] == null) {
                haut.append("  *************   ");
            } else {
                haut.append("  *-----------*   ");
            }
        }
        System.out.println(haut);

        // Nom de la carte
        StringBuilder nom = new StringBuilder();
        for (int i = 0; i < NB_EMPLACEMENTS; i++) {
            if (ligne[i] == null) {
                haut.append("  *           *   ");
            } else {
                nom.append("  | " + String.format("%-10s", ligne[i].getNom()) + "|   ");
            }
        }
        System.out.println(nom);

        // Séparateur nom / stats
        StringBuilder sep = new StringBuilder();
        for (int i = 0; i < NB_EMPLACEMENTS; i++) {
            if (ligne[i] == null) {
                sep.append("  *           *   ");
            } else {
                sep.append("  |-----------|   ");
            }
        }
        System.out.println(sep);

        // PV
        StringBuilder pv = new StringBuilder();
        for (int i = 0; i < NB_EMPLACEMENTS; i++) {
            if (ligne[i] == null) {
                pv.append("  *           *   ");
            } else {
                pv.append("  | PV: " + String.format("%-5s", ligne[i].getVie()) + "|   ");
            }
        }
        System.out.println(pv);

        // Attaque (seulement pour les animaux)
        StringBuilder att = new StringBuilder();
        for (int i = 0; i < NB_EMPLACEMENTS; i++) {
            if (ligne[i] == null) {
                att.append("  *           *   ");
            } else if (ligne[i] instanceof Animal) {
                Animal a = (Animal) ligne[i];
                att.append("  | Att: " + String.format("%-4s", a.getAttaque()) + "|   ");
            } else {
                att.append("  |           |   ");
            }
        }
        System.out.println(att);

        // Volant (seulement pour les animaux volants)
        StringBuilder volant = new StringBuilder();
        for (int i = 0; i < NB_EMPLACEMENTS; i++) {
            if (ligne[i] == null) {
                volant.append("  *           *   ");
            } else if (ligne[i] instanceof Animal && ((Animal) ligne[i]).isVolant()) {
                volant.append("  | Volant    |   ");
            } else {
                volant.append("  |           |   ");
            }
        }
        System.out.println(volant);

        // Ligne du bas de chaque carte
        StringBuilder bas = new StringBuilder();
        for (int i = 0; i < NB_EMPLACEMENTS; i++) {
            if (ligne[i] == null) {
                bas.append("  *************   ");
            } else {
                bas.append("  *-----------*   ");
            }
        }
        System.out.println(bas);
    }

    private String ligneToString(Carte[] ligne) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < NB_EMPLACEMENTS; i++) {
            if (ligne[i] == null) {
                sb.append("[ vide ] ");
            } else {
                sb.append("[").append(ligne[i].getNom()).append(" PV:").append(ligne[i].getVie()).append("] ");
            }
        }
        return sb.toString();
    }



}
