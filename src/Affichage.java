public class Affichage {
    private char[][] grille = new char[8][8];
    public char[][] InitGrille(){

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                // Case d4
                if (i == 3 && j == 3) {
                    grille[i][j] = 'B';
                }
                // Case e4
                else if(i == 3&& j == 4){
                    grille[i][j] = 'N';
                }
                // Case d5
                else if(i == 4 && j == 3){
                    grille[i][j] = 'N';
                }
                // Case e5
                else if(i == 4 && j == 4){
                    grille[i][j] = 'B';

                }else {
                grille[i][j] = '.';
            }
        }

        }

    return grille;
    }

    public void Afficher(char[][] grille){
        for (int i = 0; i < 8; i++) {
            System.out.println();
            for (int j = 0; j < 8; j++) {

                //Espace entre caractère pour lisibilité
                System.out.print(" ");
                System.out.print(grille[i][j]);
            }

        }
    }

    public void afficheGrille(char[][] grille) {
        System.out.print("  ");
        for (int j = 0; j < grille[0].length; j++) {
            System.out.print((char)('a' + j) + " ");
        }
        System.out.println();

        for (int i = 0; i < grille.length; i++) {
            System.out.print((8 - i) + " ");
            for (int j = 0; j < grille[i].length; j++) {
                System.out.print(grille[i][j] + " ");
            }
            System.out.println();
        }
    }

}
