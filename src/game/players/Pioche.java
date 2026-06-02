package game.players;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional; // Requis pour respecter la règle 23
import cartes.Carte;
import cartes.animaux.*;

public class Pioche {
    // Règle 15 : Utilisation du préfixe m_ pour l'attribut
    private final List<Carte> m_pioche;

    public Pioche() {
        m_pioche = new ArrayList<>();
    }

    public void initialiserPiocheDeDepart() {
        for (int i = 0; i < 10; i++) {
            m_pioche.add(new Ecureuil());
        }

        m_pioche.add(new Hermine());
        m_pioche.add(new Louveteau());
        m_pioche.add(new Punaise());
        m_pioche.add(new Corbeau());
        m_pioche.add(new Punaise());

        // On mélange le tout
        Collections.shuffle(m_pioche);
    }


    public List<Carte> getPioche() {
        return new ArrayList<>(m_pioche);
    }


    public Optional<Carte> tirerCarte() {
        if (m_pioche.isEmpty()) {
            return Optional.empty(); // Règle 24 : Préférer Optional::empty() à null
        }
        return Optional.of(m_pioche.remove(0));
    }

    public void ajouterCarte(Carte carte) {
        m_pioche.add(carte);
    }

    // Règles 10 & 18 : L'affichage du rectangle ASCII a été retiré de la logique métier.
    // Règle 16 : Définition d'un toString() simple et informatif.
    @Override
    public String toString() {
        return "Pioche contenant " + m_pioche.size() + " carte(s).";
    }
}