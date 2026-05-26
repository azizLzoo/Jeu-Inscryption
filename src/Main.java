import game.players.*;
import game.*;

public class Main
{
    public static void main(String[] args)
    {
        System.out.println("Another challenger... It has been ages.");
        Joueur zya = new Joueur();
        Adversaire emre = new Adversaire();

        Jeu j = new Jeu(zya, emre);
       // j.lancerJeu();


    }
}
