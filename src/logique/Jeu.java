package logique;
import graphique.Affichage.*;

public class Jeu {

    private char[][] grille;
    private int nbNoir;
    private int nbBlanc;


    public Jeu(){
        grille = InitGrille();
        nbNoir = 2;
        nbBlanc = 2;
    }
}
