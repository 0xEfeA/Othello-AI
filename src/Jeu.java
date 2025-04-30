
public class Jeu {

    private char[][] grille ;
    private int nbNoir;
    private int nbBlanc;


    public Jeu(){
        Affichage a = new Affichage();
        grille = a.InitGrille();
        nbNoir = 2;
        nbBlanc = 2;
    }
    public char[][] getGrille() {
        return grille;
    }

}
