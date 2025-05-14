import java.util.ArrayList;

public class Jeu {

    private char[][] grille ;
    private int nbNoir;
    private int nbBlanc;
    // Couleur du joueur qui joue
    private String tourJoueur;
    private ArrayList<int[]> CoupsPossibles;// Tableau de 64 couples (x,y)
    private int nbCoupsPossibles;

    public Jeu(){
        Affichage affichage = new Affichage();
        grille = affichage.InitGrille();
        nbNoir = 2;
        nbBlanc = 2;
        tourJoueur = "Noir";
        CoupsPossibles = new ArrayList<>();
        nbCoupsPossibles= 0;
    }

    public char[][] getGrille() {
        return grille;
    }

    /**
     * Permet de jouer un coup
     * @param ligne ligne case
     * @param colonne colonne case
     */
    public void modifGrille( int ligne, int colonne) {
        if (estIllicite(ligne, colonne)) { // Cas où on veut joueur un coup illicite
            return;
        }
        char couleur = ' ';
        if(getTourJoueur().equals("Noir")) {
            couleur = 'N';
        }else {
            couleur = 'B';
        }
        //a
        assert ligne >= 0 && ligne< 8 && colonne >= 0 && colonne < 8 : " Le coup doit être joué dans les limites du jeu";
        grille[ligne][colonne] = couleur;
        switchPion(ligne,colonne);
        //Switch du tour du joueur
        if (tourJoueur.equals("Noir")) { // SI tour du noir tourjoueur devient blanc pour le prochain coup
            this.tourJoueur = "Blanc";
        }else{this.tourJoueur = "Noir";} //SI tour du blanc prochain tour est noir

    }

    public boolean estCaseVide(int l, int c) {
        return this.grille[l][c] == '.';
    }

    public String getTourJoueur() {
        return tourJoueur;
    }

    /**
     *  Renvoie si le coup est illicite ou non
     * @param l
     * @param c
     * @return
     */

    public boolean estIllicite(int l, int c) {
        // Case hors matrice ou déja occupée
        if (l < 0 || l >= 8 || c < 0 || c >= 8 || !estCaseVide(l, c)) {
            return true;
        }
        char couleur =' ';
        if(getTourJoueur().equals("Noir")){
            couleur = 'N';
        }else{couleur = 'B';}

            // Boucle qui verifie vers la gauche
            for (int i = 1; i < 8; i++) {
                if (c - i < 0) { // Cas où on arrive a la fin de la matrice
                    break;
                }
                if (grille[l][c - i] == '.') { // Cas ou on a pas de pion de couleur opposé
                    break;
                }
                if (grille[l][c - i] == couleur) { // Cas où on revient sur un pion de notre couleur
                    if (i > 1) return false;//Cas où il y a au moins une pièce adverse
                    else break;
                }
                // sinon c'est un pion adverse, on continue
            }
            // Boucle qui vérifie vers la droite
            for (int i = 1; i < 8; i++) {
                if (c + i > 7) { // Cas où on arrive a la fin de la matrice
                    break;
                }
                if (grille[l][c + i] == '.') { // Cas ou on a pas de pion de couleur opposé
                    break;
                }
                if (grille[l][c + i] == couleur) { // Cas où on revient sur un pion de notre couleur
                    if (i > 1) return false;//Cas où il y a au moins une pièce adverse
                    else break;
                }
            }
            // Boucle qui verifie vers le bas
            for (int i = 1; i < 8; i++) {
                if (l + i > 7) { // Cas où on arrive a la fin de la matrice
                    break;
                }
                if (grille[l + i][c] == '.') { // Cas ou on a pas de pion de couleur opposé
                    break;
                }
                if (grille[l + i][c] == couleur) { // Cas où on revient sur un pion de notre couleur
                    if (i > 1) return false;//Cas où il y a au moins une pièce adverse
                    else break;
                }
            }
            // Boucle qui vérifie vers le haut
            for (int i = 1; i < 8; i++) {
                if (l - i < 0) { // Cas où on arrive a la fin de la matrice
                    break;
                }
                if (grille[l - i][c] == '.') { // Cas ou on a pas de pion de couleur opposé
                    break;
                }
                if (grille[l - i][c] ==couleur) { // Cas où on revient sur un pion de notre couleur
                    if (i > 1) return false;//Cas où il y a au moins une pièce adverse
                    else break;
                }
            }
            // Boucle qui verifie vers en haut a gauche
            for (int i = 1; i < 8; i++) {
                if (l - i < 0 || c - i < 0) { // Cas où on arrive a la fin de la matrice
                    break;
                }
                if (grille[l - i][c - i] == '.') { // Cas ou on a pas de pion de couleur opposé
                    break;
                }
                if (grille[l - i][c - i] == couleur) { // Cas où on revient sur un pion de notre couleur
                    if (i > 1) return false;//Cas où il y a au moins une pièce adverse
                    else break;
                }
            }
            // Boucle qui vérifie vers en haut a droite
            for (int i = 1; i < 8; i++) {
                if (l - i < 0 || c + i > 7) { // Cas où on arrive a la fin de la matrice
                    break;
                }
                if (grille[l - i][c + i] == '.') { // Cas ou on a pas de pion de couleur opposé
                    break;
                }
                if (grille[l - i][c + i] == couleur) { // Cas où on revient sur un pion de notre couleur
                    if (i > 1) return false;//Cas où il y a au moins une pièce adverse
                    else break;
                }
            }
            // Boucle qui verifie vers en bas a gauche
            for (int i = 1; i < 8; i++) {
                if (l + i > 7 || c - i < 0) { // Cas où on arrive a la fin de la matrice
                    break;
                }
                if (grille[l + i][c - i] == '.') { // Cas ou on a pas de pion de couleur opposé
                    break;
                }
                if (grille[l + i][c - i] == couleur) { // Cas où on revient sur un pion de notre couleur
                    if (i > 1) return false;//Cas où il y a au moins une pièce adverse
                    else break;
                }
            }
            // Boucle qui vérifie en bas a droite
            for (int i = 1; i < 8; i++) {
                if (l + i > 7 || c + i > 7) { // Cas où on arrive a la fin de la matrice
                    break;
                }
                if (grille[l + i][c + i] == '.') { // Cas ou on a pas de pion de couleur opposé
                    break;
                }
                if (grille[l + i][c + i] == couleur) { // Cas où on revient sur un pion de notre couleur
                    if (i > 1) return false;//Cas où il y a au moins une pièce adverse
                    else break;
                }
            }

        return true;
    }

    /**
     * Parcours toute la matrice stock tous les coups possibles pour le joueur actuel
     *sous la forme d'un couple 2D (l,c)
     */
    public  void    calculCoupPossibles(){
        for (int l=0; l<8 ; l++){
            for (int c=0; c<8; c++){
                if(!estIllicite(l,c)){ // Si coup licite on stock (l,c) dans coup
                    CoupsPossibles.add(new int[]{l,c});
                }
            }
        }
    }

    /**
     * Calcul les coups possible et les renvoie
     * @return tableau 2D des coups possibles
     */
    public ArrayList<int[]> getCoupsPossibles() {
        calculCoupPossibles();
        return CoupsPossibles;
    }

    /**
     * Calcul le nombre d'ensemble de successeurs
     */
    public int getNbCoupsPossibles() {
        return CoupsPossibles.size();
    }

    /**
     * Switch les pions par les miens (appelé uniquement après test que le coup est licite)
     * @param l
     * @param c
     */
    public void switchPion(int l, int c){
        char couleurJoueur = ' ';
        char couleurOppose = ' ';
        if(getTourJoueur().equals("Noir")){
            couleurJoueur = 'N';
            couleurOppose = 'B';

        }else{couleurOppose = 'N';
            couleurJoueur = 'B';
        }
        //vers la droite
        while (getCase(l+1,c)==couleurOppose){
            grille[l+1][c]=couleurJoueur;
        }
        //vers la gauche
        while (getCase(l-1,c)==couleurOppose){
            grille[l-1][c]=couleurJoueur;
        }
        //vers le haut
        while (getCase(l,c+1)==couleurOppose){
            grille[l][c+1]=couleurJoueur;
        }
        //vers le bas
        while (getCase(l,c-1)==couleurOppose){
            grille[l][c-1]=couleurJoueur;
        }
        //en haut à gauche
        while (getCase(l-1,c-1)==couleurOppose){
            grille[l-1][c-1]=couleurJoueur;
        }
        //En haut à droite
        while (getCase(l+1,c+1)==couleurOppose){
            grille[l+1][c+1]=couleurJoueur;
        }//En bas à gauche
        while (getCase(l-1,c-1)==couleurOppose){
            grille[l-1][c-1]=couleurJoueur;
        }//En bas à droite
        while (getCase(l-1,c+1)==couleurOppose){
            grille[l-1][c+1]=couleurJoueur;
        }
        }


    /**
     * Renvoie la case (l,c)
     * @param l
     * @param c
     * @return
     */
    public char getCase(int l, int c){
        return grille[l][c];
        }


    /**
     * Function to string pour agfficher les successeurs
      */
   public void afficherCoupPossible(){
       System.out.print("Coups Possibles à jouer: ");
       for(int[] c : getCoupsPossibles()){
           System.out.print("(" + c[0] + "," +c[1] + ")");
           grille[c[0]][c[1]] = '*';
       }
   }
}





