package game.players;
import cartes.Carte;
import game.Plateau;
import java.util.Scanner;
import cartes.animaux.Animal;

public class Joueur {
    private Integer _compteurOs;
    private Integer _score;
    private Deck _main;
    private Pioche _pioche;


    public Joueur() {
        this._compteurOs = 0;
        this._main = new Deck();
        this._pioche = new Pioche();
        _pioche.initialiserPiocheDeDepart();
        this._score = 0;
    }

    public int getScore() {
        return _score;
    }

    public Pioche getPioche() {return _pioche;}

    public Deck getMain() {return _main;}
    public Carte getCarte(Integer index) {
        return _main.getCarte(index);
    }
    public Carte piocher() {
        Carte carteTire = _pioche.tirerCarte();
        _main.ajouterCarte(carteTire);
        return carteTire;
    }

    public String afficherMain() {
        String main ="";
        for(int i=0; i<_main.getDeck().size(); i++) {
            main += "Carte " + (i+1) + " : " + getCarte(i).getNom() + System.lineSeparator();
        }
        return main;
    }

    public void placerCarte(Carte carte, Integer position, Plateau plateau) {

        if (!plateau.emplacementLibreJoueur(position)) {
            System.out.println("Emplacement occupé ! Choisissez une autre position.");
            return;
        }

        if (!(carte instanceof Animal)) {
            // Obstacles ou autres cartes sans coût
            plateau.placerCarteJoueur(carte, position);
            _main.retirerCarte(carte);
            return;
        }

        Animal animal = (Animal) carte;
        int coutSang = animal.getSang();
        int coutOs   = animal.getOs();

        if (coutOs > 0) {
            if (_compteurOs < coutOs) {
                System.out.println("Pas assez d'os ! (besoin : " + coutOs + ", dispo : " + _compteurOs + ")");
                return;
            }
            _compteurOs -= coutOs;
            System.out.println("Vous dépensez " + coutOs + " os. Os restants : " + _compteurOs);
        }

        if (coutSang > 0) {
            if (!demanderSacrifices(coutSang, plateau)) {
                if (coutOs > 0) {
                    _compteurOs += coutOs;
                    System.out.println("Action annulée. Os remboursés : " + _compteurOs);
                }
                return; // sacrifices insuffisants ou annulés
            }
        }

        // --- Placement ---

        plateau.placerCarteJoueur(carte, position);
        _main.retirerCarte(carte);
        System.out.println(carte.getNom() + " placé en position " + position + ".");
    }

    /**
     * Demande au joueur de choisir des cartes à sacrifier pour payer le coût en sang.
     * Chaque carte sacrifiée vaut 1 sang. Les os sont récupérés.
     */
    private boolean demanderSacrifices(int coutSang, Plateau plateau) {
        // Compter les cartes disponibles sur le plateau pour sacrifice
        int cartesDisponibles = 0;
        for (int i = 0; i < Plateau.NB_EMPLACEMENTS; i++) {
            if (plateau.getCarteJoueur(i) != null) cartesDisponibles++;
        }

        if (cartesDisponibles < coutSang) {
            System.out.println("Pas assez de créatures à sacrifier ! (besoin : " + coutSang + ")");
            return false;
        }

        System.out.println("Choisissez " + coutSang + " créature(s) à sacrifier :");
        plateau.afficherPlateau();

        int sacrificesEffectues = 0;
        Scanner scanner = new Scanner(System.in);

        while (sacrificesEffectues < coutSang) {
            System.out.print("Position de la créature à sacrifier (0-3) : ");
            int pos = scanner.nextInt();

            if (pos < 0 || pos >= Plateau.NB_EMPLACEMENTS) {
                System.out.println("Position invalide.");
                continue;
            }

            Carte cible = plateau.getCarteJoueur(pos);
            if (cible == null) {
                System.out.println("Aucune créature à cette position.");
                continue;
            }

            // Sacrifice : on retire la carte et on gagne 1 os
            plateau.retirerCarteJoueur(pos);
            gagnerOs(1);
            System.out.println(cible.getNom() + " sacrifié ! +1 os.");
            sacrificesEffectues++;
        }

        return true;
    }

    /*
     Ajoute des os au compteur (appelé quand une créature meurt ou est sacrifiée).
     */
    public void gagnerOs(int quantite) {
        _compteurOs += quantite;
        System.out.println("Os totaux : " + _compteurOs);
    }

    public int getCompteurOs() {
        return _compteurOs;
    }
}
