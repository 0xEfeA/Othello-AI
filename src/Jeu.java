
public class Jeu {

    private char[][] grille ;
    private int nbNoir;
    private int nbBlanc;


    public Jeu(){
        Affichage affichage = new Affichage();
        grille = affichage.InitGrille();
        nbNoir = 2;
        nbBlanc = 2;
    }

    public char[][] getGrille() {
        return grille;
    }

    public void modifGrille(char c, int ligne, int colonne) {
        assert ligne >= 0 && ligne< 8 && colonne >= 0 && colonne < 8 : " Le coup doit être joué dans les limites du jeu";
        assert c == 'B' || c == 'N': "Le coups doit être noir ou blanc";
        grille[ligne][colonne] = c;

    }

    public boolean estCaseVide(int l, int c) {
        return this.grille[l][c] == '.';
    }





}
