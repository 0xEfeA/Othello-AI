import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Objects;

public class Jeu {
    private int scoreNoir ;
    private int scoreBlanc;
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
        scoreNoir = 2;
        scoreBlanc = 2;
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
this.grille[ligne][colonne] = couleur;
        switchPion(ligne,colonne);
        //Switch du tour du joueur
        if (tourJoueur.equals("Noir")) { // SI tour du noir tourjoueur devient blanc pour le prochain coup
            this.tourJoueur = "Blanc";
        }else{this.tourJoueur = "Noir";} //SI tour du blanc prochain tour est noir

    }

    public char[][] jouerCoup(int ligne, int colonne, char[][] grille) {
        if (estIllicite(ligne, colonne)) { // Cas où on veut joueur un coup illicite
            return grille;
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
        return grille;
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
        CoupsPossibles.clear();//Clear au début pour éviter accumulation
        for (int l=0; l<8 ; l++){
            for (int c=0; c<8; c++){
                if(!estIllicite(l,c)){ // Si coup licite on stock (l,c) dans coup
                    CoupsPossibles.add(new int[]{l,c});
                }
            }
        }
    }

    /**
     * Renvoie les successeurs d'un état en parametre
     * @param grille
     * @return
     */
    public ArrayList<int[]> calculCoupPossibles(char[][]grille){
        ArrayList<int[]> coups = new ArrayList();
        for (int l=0; l<8 ; l++){
            for (int c=0; c<8; c++){
                if(!estIllicite(l,c)){ // Si coup licite on stock (l,c) dans coup
                    coups.add(new int[]{l,c});
                }
            }
        }
        return coups;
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
    public void switchPion(int l, int c) {
        char joueur=' ';
        char adversaire =' ';
        if(getTourJoueur().equals("Noir")){
            joueur='N';
            adversaire='B';
        }else{joueur='B';
        adversaire='N';}
        grille[l][c]=joueur; // On place le pion qui vient d'être joué avant de SWITCH
        ArrayList<int[]> aSwitcher = new ArrayList<>();
        for (int i = 1; i < 8; i++) {
            int mouvement = c-i; // vers la gauche
            if(mouvement<0){ //si on atteint le bord
                break;
            }
            if(grille[l][mouvement]==adversaire){
                aSwitcher.add(new int[]{l,mouvement});// On stock ce pion pour le switcher
            } else if (grille[l][mouvement]==joueur) {// quand on revient sur notre pion on switch tous ceux stockés
                for (int[] pion : aSwitcher) {
                    grille[pion[0]][pion[1]]=joueur;
                }
                break;
            }else {

                break;}
        }aSwitcher.clear();
        for (int i = 1; i < 8; i++) {
            int mouvement = c+i; // vers la droite
            if(mouvement>7){ //si on atteint le bord
                break;
            }
            if(grille[l][mouvement]==adversaire){
                aSwitcher.add(new int[]{l,mouvement});// On stock ce pion pour le switcher
            } else if (grille[l][mouvement]==joueur) {// quand on revient sur notre pion on switch tous ceux stockés
                for (int[] pion : aSwitcher) {
                    grille[pion[0]][pion[1]]=joueur;
                }
                break;
            }else {

                break;}
        }aSwitcher.clear();
        for (int i = 1; i < 8; i++) {
            int mouvement = l-i; // vers le bas
            if(mouvement<0){ //si on atteint le bord
                break;
            }
            if(grille[mouvement][c]==adversaire){
                aSwitcher.add(new int[]{mouvement,c});// On stock ce pion pour le switcher
            } else if (grille[mouvement][c]==joueur) {// quand on revient sur notre pion on switch tous ceux stockés
                for (int[] pion : aSwitcher) {
                    grille[pion[0]][pion[1]]=joueur;
                }
                break;
            }else {

                break;}
        }aSwitcher.clear();
        for (int i = 1; i < 8; i++) {
            int mouvement = l+i; // vers le haut
            if(mouvement>7){ //si on atteint le bord
                break;
            }
            if(grille[mouvement][c]==adversaire){
                aSwitcher.add(new int[]{mouvement,c});// On stock ce pion pour le switcher
            } else if (grille[mouvement][c]==joueur) {// quand on revient sur notre pion on switch tous ceux stockés
                for (int[] pion : aSwitcher) {
                    grille[pion[0]][pion[1]]=joueur;
                }
                break;
            }else {

                break;}
        }aSwitcher.clear();
        for (int i = 1; i < 8; i++) {
            int mouvementVertical = l-i; // vers le bas
            int mouvementHorizontal = c-i; //vers la gauche
            if(mouvementHorizontal<0){
                break;
            }
            if(mouvementVertical<0){ //si on atteint le bord
                break;
            }
            if(grille[mouvementVertical][mouvementHorizontal]==adversaire){
                aSwitcher.add(new int[]{mouvementVertical,mouvementHorizontal});// On stock ce pion pour le switcher
            } else if (grille[mouvementVertical][mouvementHorizontal]==joueur) {// quand on revient sur notre pion on switch tous ceux stockés
                for (int[] pion : aSwitcher) {
                    grille[pion[0]][pion[1]]=joueur;
                }
                break;
            }else {

                break;}
        }aSwitcher.clear();
        for (int i = 1; i < 8; i++) {
            int mouvementVertical = l-i; // vers le bas
            int mouvementHorizontal = c+i; //vers la gauche
            if(mouvementHorizontal>7){
                break;
            }
            if(mouvementVertical<0){ //si on atteint le bord
                break;
            }
            if(grille[mouvementVertical][mouvementHorizontal]==adversaire){
                aSwitcher.add(new int[]{mouvementVertical,mouvementHorizontal});// On stock ce pion pour le switcher
            } else if (grille[mouvementVertical][mouvementHorizontal]==joueur) {// quand on revient sur notre pion on switch tous ceux stockés
                for (int[] pion : aSwitcher) {
                    grille[pion[0]][pion[1]]=joueur;
                }
                break;
            }else {

                break;}
        }aSwitcher.clear();
        for (int i = 1; i < 8; i++) {
            int mouvementVertical = l+i; // vers le bas
            int mouvementHorizontal = c-i; //vers la gauche
            if(mouvementHorizontal<0){
                break;
            }
            if(mouvementVertical>7){ //si on atteint le bord
                break;
            }
            if(grille[mouvementVertical][mouvementHorizontal]==adversaire){
                aSwitcher.add(new int[]{mouvementVertical,mouvementHorizontal});// On stock ce pion pour le switcher
            } else if (grille[mouvementVertical][mouvementHorizontal]==joueur) {// quand on revient sur notre pion on switch tous ceux stockés
                for (int[] pion : aSwitcher) {
                    grille[pion[0]][pion[1]]=joueur;
                }
                break;
            }else {

                break;}
        }aSwitcher.clear();
        for (int i = 1; i < 8; i++) {
            int mouvementVertical = l+i; // vers le bas
            int mouvementHorizontal = c+i; //vers la gauche
            if(mouvementHorizontal>7){
                break;
            }
            if(mouvementVertical>7){ //si on atteint le bord
                break;
            }
            if(grille[mouvementVertical][mouvementHorizontal]==adversaire){
                aSwitcher.add(new int[]{mouvementVertical,mouvementHorizontal});// On stock ce pion pour le switcher
            } else if (grille[mouvementVertical][mouvementHorizontal]==joueur) {// quand on revient sur notre pion on switch tous ceux stockés
                for (int[] pion : aSwitcher) {
                    grille[pion[0]][pion[1]]=joueur;
                }
                break;
            }else {

                break;}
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
               //grille[c[0]][c[1]] = '*';
       }
   }

    /**
     * calcul le score du joueur noir
     * @return
     */
   public void calculScoreNoir(){
       int score = 0;
       for (int l=0; l<8; l++){
           for (int c=0; c<8; c++){
               if(grille[l][c] == 'N'){
                   score++;
               }
           }
       }
       scoreNoir = score;


   }

    /**
     * calcul le score du joueur blanc
     * @return
     */
    public void calculScoreBlanc(){
        int score = 0;
        for (int l=0; l<8; l++){
            for (int c=0; c<8; c++){
                if(grille[l][c] == 'B'){
                    score++;
                }
            }
        }
        scoreBlanc = score;

    }

    /**
     * renvoie score noir
     * @return
     */
    public int getScoreNoir(){
        return scoreNoir;
    }

    /**
     * renvoie score blanc
     * @return
     */
    public int getScoreBlanc(){
        return scoreBlanc;
    }

    public void nettoyerGrille(){
        for (int l=0; l<8; l++){
            for (int c=0; c<8; c++){
                if(grille[l][c] == '*'){
                    grille[l][c]='.';
                }
            }
        }
    }

    /**
     * Evaluation
     * @param profondeur
     * @param grille
     * @return
     */
    public double  evaluation(int profondeur, char[][] grille){
        ArrayList<int[]> successeurs = calculCoupPossibles(grille);
        String joueurActuel = getTourJoueur();
        if (successeurs.isEmpty()){ //Etat final
            if(getScoreNoir()==getScoreBlanc()){ // Match nul
                return 0;
            } else if (getScoreNoir()>getScoreBlanc()) { //joueur gagne
                return Double.POSITIVE_INFINITY;
            }else { // Machine gagne
                return Double.NEGATIVE_INFINITY;

            }
        }
        if (profondeur==0){
            return eval0(grille);
        }
        double score_max;
        double score_min;
        if (joueurActuel.equals("Blanc")){
            score_max = Double.NEGATIVE_INFINITY;
            for (int[] s : successeurs) {
                score_max = Math.max(score_max, evaluation(profondeur-1, jouerCoup(s[0],s[1],grille)));
            }
            return score_max;
        }else {
            score_min = Double.POSITIVE_INFINITY;
            for (int[] s : successeurs) {
                score_min = Math.min(score_min, evaluation(profondeur-1, jouerCoup(s[0],s[1],grille)));
            }
            return score_min;

        }

    }

    /**
     * Eval0 renvoie un score évaluant l'état actuel
     * @param grille
     * @return int
     */
    public int eval0(char[][] grille){
        String joueurActuel = getTourJoueur();
        char couleurActuel = ' ';
        char couleurAdv =' ';
        if (joueurActuel.equals("Noir")){
            couleurActuel = 'N';
            couleurAdv = 'B';
        }else {couleurActuel = 'B';
        couleurAdv = 'N';
        }
        int pionJoueur = 0;
        int pionAdversaire = 0;

        for (int l=0; l<8; l++){
            for (int c=0; c<8; c++){
                if (grille[l][c]==couleurActuel){
                    pionJoueur++;
                }else if (grille[l][c]==couleurAdv){
                    pionAdversaire++;
                }
            }
        }
        return pionJoueur-pionAdversaire;
    }
    public char[][] minimax(char[][] grille, int profondeur){
        ArrayList<int[]> successeurs = calculCoupPossibles(grille);
        double  score_max = Double.NEGATIVE_INFINITY;
        char[][] etat_sortie = grille.clone();
        double score= 0;
        for (int[] s : successeurs) {
            score = evaluation(profondeur,grille);
            if (score>score_max){
                score_max = score;
                etat_sortie = jouerCoup(s[0],s[1],grille);
            }
        }
        return etat_sortie;


    }
}





