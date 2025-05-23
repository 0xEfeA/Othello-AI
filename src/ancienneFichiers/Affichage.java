package ancienneFichiers;

public class Affichage {
    private char[][] grille = new char[8][8];
    void affichage() {
        grille = this.InitGrille();
    }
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
        System.out.print("   ");
        //ancienneFichiers.Affichage numéro ligne
        for (int i = 0; i < 8; i++) {
            System.out.print(i +" ");
        }
        System.out.println();

        for (int i = 0; i < 8; i++) {
            //ancienneFichiers.Affichage numéro colonne
            System.out.print(i +" ");

            for (int j = 0; j < 8; j++) {

                System.out.print(" "+grille[i][j]);
            }
            System.out.println();


        }
    }



}
