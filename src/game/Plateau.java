package game;

import cartes.Carte;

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
        Carte copie = new Carte(_ligneAdversaire[position]);
        return copie;
    }

    public Carte getCarteJoueur(int position) {
        Carte copie = new Carte(_ligneJoueur[position]);
        return copie;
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
        System.out.println("Ligne annonce  : " + ligneToString(_ligneAnnonce));
        System.out.println("Ligne adversaire: " + ligneToString(_ligneAdversaire));
        System.out.println("Ligne joueur   : " + ligneToString(_ligneJoueur));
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
