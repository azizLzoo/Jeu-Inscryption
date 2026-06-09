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

    public void placerCarteJoueur(Carte carte, int position){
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
        System.out.println(construireLigne(_ligneAnnonce));
        System.out.println("   A1              A2                 A3               A4   ");
        System.out.println("   ||              ||                  ||              ||   ");
        System.out.println("   \\/              \\/                  \\/              \\/   ");
        System.out.println(construireLigne(_ligneAdversaire));
        System.out.println(construireLigne(_ligneJoueur));
        System.out.println("   B1                B2                B3             B4   ");
    }

    private String construireLigne(Carte[] ligne) {
        StringBuilder haut    = new StringBuilder();
        StringBuilder nom     = new StringBuilder();
        StringBuilder sep     = new StringBuilder();
        StringBuilder pv      = new StringBuilder();
        StringBuilder att     = new StringBuilder();
        StringBuilder volant  = new StringBuilder();
        StringBuilder bas     = new StringBuilder();

        for (int i = 0; i < NB_EMPLACEMENTS; i++) {
            Carte c = ligne[i];
            if (c == null) {
                haut.append("  *************  ");
                nom.append("  *           *  ");
                sep.append("  *           *  ");
                pv.append("  *           *  ");
                att.append("  *           *  ");
                volant.append("  *           *  ");
                bas.append("  *************  ");
            } else {
                boolean estAnimal = c instanceof cartes.animaux.Animal;
                cartes.animaux.Animal a = estAnimal ? (cartes.animaux.Animal) c : null;

                haut.append("  *-----------*  ");
                nom.append("  | ").append(String.format("%-10s", c.getNom())).append("|  ");
                sep.append("  |-----------|  ");
                pv.append("  | PV: ").append(String.format("%-6s", c.getVie())).append("|  ");

                if (estAnimal) {
                    att.append("  | Att: ").append(String.format("%-5s", a.getPuissanceAttaque())).append("|  ");
                    volant.append(a.estVolant()
                            ? "  | Volant    |  "
                            : "  |           |  ");
                } else {
                    att.append("  |           |  ");
                    volant.append("  |           |  ");
                }
                bas.append("  *-----------*  ");
            }
        }

        return haut + "\n" + nom + "\n" + sep + "\n"
                + pv + "\n" + att + "\n" + volant + "\n" + bas;
    }



}
