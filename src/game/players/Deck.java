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
        List<Carte> copie = new ArrayList<>();
        for(int i =0; i< _deck.size(); i++) {
            copie.add(new Carte(_deck.get(i)));
        }
        return copie;
    }
    public int getNombreCartes() {return _deck.size();}
    public Carte getCarte(Integer i) {
        return new Carte(_deck.get(i));
    }

    public void ajouterCarte(Carte carte) {
        _deck.add(carte);
    }

    public void retirerCarte(Carte carte) {
        if(!_deck.contains(carte)) return;
        _deck.remove(carte);

    }
}
