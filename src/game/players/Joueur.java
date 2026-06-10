package game.players;

import cartes.Carte;
import java.util.Optional;

public class Joueur {

    private int m_compteurOs;
    private int m_score;
    private Deck m_main;
    private final Pioche m_pioche;

    public Joueur() {
        m_compteurOs = 0;
        m_main = new Deck();
        m_pioche = new Pioche();
        m_pioche.initialiserPiocheDeDepart();
        m_score = 0;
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
        Optional<Carte> carteTiree = m_pioche.tirerCarte();
        carteTiree.ifPresent(carte -> m_main.ajouterCarte(carte));
        return carteTiree;
    }

    public String afficherMain() {
        String main = "";
        for (int i = 0; i < m_main.getDeck().size(); i++) {
            Carte carte = getCarte(i);
            String pouvoir = carte.getNomPouvoir();
            String lignePouvoir = pouvoir.isEmpty() ? "" : " [Pouvoir : " + pouvoir + "]";
            main += String.format("Carte %d : %s [PV: %d] [Attaque : %d] [Sang : %d] [Os : %d]%s\n",
                    (i + 1),
                    carte.getNom(),
                    carte.getVie(),
                    carte.getPuissanceAttaque(),
                    carte.getSang(),
                    carte.getOs(),
                    lignePouvoir
            );
        }
        return main;
    }

    public void reinitialiser() {
        m_score = 0;
        m_compteurOs = 0;
        m_main = new Deck();
        m_pioche.initialiserPiocheDeDepart();
    }

    public void gagnerOs(int quantite) {
        m_compteurOs += quantite;
    }

    public int getCompteurOs() {
        return m_compteurOs;
    }

    public void depenseOs(int montant) {
        m_compteurOs -= montant;
        if (m_compteurOs < 0) {
            m_compteurOs = 0;
        }
    }

    @Override
    public String toString() {
        return "Joueur [Score: " + m_score + ", Os: " + m_compteurOs
                + ", Cartes en main: " + m_main.getNombreCartes() + "]";
    }
}