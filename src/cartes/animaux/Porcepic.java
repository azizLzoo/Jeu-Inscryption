package cartes.animaux;

public class Porcepic extends Animal{
    public Porcepic() {super("Porc-épic", 2, 1, 1, 0, false);

    }
    @Override
    public boolean subirPiquesPointues() {
        return true;
    }
}


