
public class Jeu {

    private Affichage grille = new Affichage();
    private int nbNoir;
    private int nbBlanc;


    public Jeu(){
        grille.InitGrille();
        nbNoir = 2;
        nbBlanc = 2;
    }
}
