public class Etat {
    private char[][] grille = new char[8][8] ;


    /**
     * Constructor
     */
    public Etat(){
        this.etatInitial();
    }

    /**
     * Function pour initialiser les cases d'un new etat
     * @return
     */
    public char[][] etatInitial(){

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                    grille[i][j] = '.';
            }

        }

        return grille;
    }


    /**
     * Function pour afficher un etat donné
     */
    public void afficherEtat(){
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

    /**
     * Permet de jouer un coup
     * @param ligne ligne case
     * @param colonne colonne case
     * @param  valeur (N or B)
     */
    public void modifEtat(int ligne, int colonne, char valeur) {
        grille[ligne][colonne] = valeur;
    }

    public char[][] getEtat() {
        return grille;
    }
}
