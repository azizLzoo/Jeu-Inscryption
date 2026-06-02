package game.players;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import cartes.Carte;
import cartes.animaux.*;

public class Pioche {
    private List<Carte> _pioche;

    public Pioche() {
        _pioche = new ArrayList<>();
    }

    public void initialiserPiocheDeDepart() {
        for (int i = 0; i < 10; i++) {
            this._pioche.add(new Ecureuil());
        }

        this._pioche.add(new Hermine());
        this._pioche.add(new Louveteau());
        this._pioche.add(new Punaise());
        this._pioche.add(new Corbeau());
        this._pioche.add(new Punaise());

        // On mélange le tout
        Collections.shuffle(_pioche);
    }

    public List<Carte> getPioche() {
        List<Carte> copie = new ArrayList<>();
        for(int i =0; i<_pioche.size(); i++)    
        {
            copie.add(new Carte(_pioche.get(i)));
        }
        return copie;}

    public Carte tirerCarte() {
        if(_pioche.isEmpty()) {
        return null;
        }
        return _pioche.remove(0);
    }

    public void ajouterCarte(Carte carte) {
        _pioche.add(carte);
    }

    public String afficherPioche() {
        String pioche = "";
        pioche += "Pioche\n";
        pioche += "*-----------*\n";
        pioche += "|           |\n";
        pioche += "|           |\n";
        pioche += "|   " + String.format("%-6s", _pioche.size()) + "   |\n";
        pioche += "|  cartes   |\n";
        pioche += "|           |\n";
        pioche += "*-----------*\n";

        return pioche;
    }

    @Override
    public String toString() {
        return afficherPioche();
    }
}
