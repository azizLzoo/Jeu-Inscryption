package game.players;
import java.util.ArrayList;
import java.util.List;
import cartes.Carte;

public class Deck {
    private List<Carte> _deck;

    public Deck() {
        _deck = new ArrayList<>();
    }

    public List<Carte> getDeck() {
        return _deck;
    }

    public void ajouterCarte(Carte carte) {
        _deck.add(carte);
    }

    public void retirerCarte(Carte carte) {
        if(!_deck.contains(carte)) return;
        _deck.remove(carte);

    }
}
