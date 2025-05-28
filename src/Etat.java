public class Etat {
    private char[][] grille = new char[8][8] ;
    private int NombreDeCasesNoir;
    private int NombreDeCaseBlanc;
    private int nombreDeSucc;
    private int nombreDeSuccAdv;

    /**
     * Constructor
     */
    public Etat(){
        this.etatInitial();
        this.nombreDeSucc= 0;
        this.nombreDeSuccAdv= 0;
    }

    /**
     * constructeur de Copie
     */
    public Etat(Etat etat) {
        this.grille = new char[8][8];
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                this.grille[i][j] = etat.grille[i][j];
            }
        }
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


    /**
     * calcul le nombre de cases noir
     * @return
     */
    private void calculNombreDeCaseNoir(){
        for (int l=0; l<8; l++){
            for (int c=0; c<8; c++){
                if(grille[l][c] == 'N'){
                    NombreDeCasesNoir++;
                }
            }
        }
    }

    /**
     * calcul le nombre de cases blanc
     * @return
     */
    private void calculNombreDeCaseBlanc(){
        for (int l=0; l<8; l++){
            for (int c=0; c<8; c++){
                if(grille[l][c] == 'B'){
                    NombreDeCaseBlanc++;
                }
            }
        }
    }

    /**
     * renvoie score noir
     * @return
     */
    public int getNombreDeCasesNoir(){
        calculNombreDeCaseNoir();
        return NombreDeCasesNoir;
    }

    /**
     * renvoie score blanc
     * @return
     */
    public int getNombreDeCaseBlanc(){
        calculNombreDeCaseBlanc();
        return NombreDeCaseBlanc;
    }

    public int getNombreDeSucc() {
        return nombreDeSucc;
    }

    public void setNombreDeSucc(int nombreDeSucc) {
        this.nombreDeSucc = nombreDeSucc;
    }

    public int getNombreDeSuccAdv() {
        return nombreDeSuccAdv;
    }

    public void setNombreDeSuccAdv(int nombreDeSuccAdv) {
        this.nombreDeSuccAdv = nombreDeSuccAdv;
    }
}
