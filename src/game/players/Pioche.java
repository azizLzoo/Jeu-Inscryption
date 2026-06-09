package game.players;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import cartes.Carte;
import java.util.Random;
import cartes.animaux.*;

public class Pioche {

    private final List<Carte> m_pioche;

    public Pioche() {
        m_pioche = new ArrayList<>();
    }

    public void initialiserPiocheDeDepart() {
        m_pioche.clear();
        List<Carte> cartesRares = new ArrayList<>();
        cartesRares.add(new Hermine());
        cartesRares.add(new Louveteau());
        cartesRares.add(new Punaise());
        cartesRares.add(new Corbeau());
        cartesRares.add(new Loup());
        cartesRares.add(new Grizzly());
        cartesRares.add(new Moineau());
        cartesRares.add(new Vipere());
        cartesRares.add(new Porcepic());
        cartesRares.add(new Elan());
        cartesRares.add(new Coyote());

        Random random = new Random();

        for (int i = 0; i < 15; i++) {
            int tirage = random.nextInt(100);
            if (tirage < 60) {
                // 60% de chance d' Ecureuil
                m_pioche.add(new Ecureuil());
            } else {
                // 40% de chance carte rares
                int index = random.nextInt(cartesRares.size());
                m_pioche.add(cartesRares.get(index));
            }
        }

        Collections.shuffle(m_pioche);
    }


    public List<Carte> getPioche() {
        return new ArrayList<>(m_pioche);
    }


    public Optional<Carte> tirerCarte() {
        if (m_pioche.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(m_pioche.remove(0));
    }

    public void ajouterCarte(Carte carte) {
        m_pioche.add(carte);
    }


    @Override
    public String toString() {
        return "Pioche contenant " + m_pioche.size() + " carte(s).";
    }
}