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

        // 2. Si une carte est présente, on l'ajoute à la main (Règle 15 : m_main)
        // La méthode 'ifPresent' exécute le code SEULEMENT si la boîte n'est pas vide.
        carteTire.ifPresent(carte -> {
            m_main.ajouterCarte(carte);
        });

        // 3. On renvoie l'Optional (Règle 23 : pas de return null !)
        return carteTire;
    }

    public String afficherMain() {
        String main ="";
        for(int i=0; i<m_main.getDeck() .size(); i++) {
            main += "Carte " + (i+1) + " : " + getCarte(i).getNom() + System.lineSeparator();
        }
        return main;
    }



    public String gagnerOs(int quantite) {
        m_compteurOs += quantite;
        return "Os totaux : " + m_compteurOs;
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