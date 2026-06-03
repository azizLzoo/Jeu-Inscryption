package game.players;

import cartes.Carte;
import java.util.Optional;

public class Joueur {
    // Règle 15 : Uniformisation du préfixe m_ pour l'encapsulation forte
    // Règle (CM2.1 Références) : Utilisation des types primitifs 'int' au lieu de 'Integer'
    private int m_compteurOs;
    private int m_score;
    private final Deck m_main;
    private final Pioche m_pioche;

    public Joueur() {
        // Règle 15 : Tous les attributs sont proprement initialisés dans le constructeur
        this.m_compteurOs = 0;
        this.m_main = new Deck();
        this.m_pioche = new Pioche();
        this.m_pioche.initialiserPiocheDeDepart();
        this.m_score = 0;
    }

    public int getScore() {
        return m_score;
    }
    public void gagnerPoint(int points) {
        m_score += points;
    }
    public Pioche getPioche() {
        return m_pioche;
    }

    public Deck getMain() {
        return m_main;
    }

    public Carte getCarte(int index) {
        return m_main.getCarte(index);
    }

    public Optional<Carte> piocher() {
        Optional<Carte> carteTire = m_pioche.tirerCarte();

        carteTire.ifPresent(carte -> {
            m_main.ajouterCarte(carte);
        });

        return carteTire;
    }

    public String afficherMain() {
        String main ="";
        for(int i=0; i<m_main.getDeck() .size(); i++) {
            main += "Carte " + (i+1) + " : " + getCarte(i).getNom() + System.lineSeparator();
        }
        return main;
    }



    public void gagnerOs(int quantite) {
        m_compteurOs += quantite;
    }

    public int getCompteurOs() {
        return m_compteurOs;
    }

    // Règle 16 : Obligation de définir toString() pour chaque classe
    @Override
    public String toString() {
        return "Joueur [Score: " + m_score + ", Os: " + m_compteurOs + ", Cartes en main: " + m_main.getNombreCartes() + "]";
    }
}