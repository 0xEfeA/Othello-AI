
public class Jeu {

    private char[][] grille ;
    private int nbNoir;
    private int nbBlanc;
    // Couleur du joueur qui joue
    private String tourJoueur;
    private int[][] CoupsPossibles;// Tableau de 64 couples (x,y)
    private int nbCoupsPossibles;

    public Jeu(){
        Affichage affichage = new Affichage();
        grille = affichage.InitGrille();
        nbNoir = 2;
        nbBlanc = 2;
        tourJoueur = "Noir";
        CoupsPossibles = new int[64][2];
        nbCoupsPossibles = 0;
    }

    public char[][] getGrille() {
        return grille;
    }

    /**
     * Permet de jouer un coup
     * @param c couleur du joueur
     * @param ligne ligne case
     * @param colonne colonne case
     */
    public void modifGrille(char c, int ligne, int colonne) {
        if (estIllicite(ligne, colonne)) { // Cas où on veut joueur un coup illicite
            return;
        }
        if (tourJoueur.equals("Noir")) { // SI tour du noir tourjoueur devient blanc pour le prochain coup
            this.tourJoueur = "Blanc";
        }else{this.tourJoueur = "Noir";} //SI tour du blanc prochain tour est noir
        assert ligne >= 0 && ligne< 8 && colonne >= 0 && colonne < 8 : " Le coup doit être joué dans les limites du jeu";
        assert c == 'B' || c == 'N': "Le coups doit être noir ou blanc";
        grille[ligne][colonne] = c;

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

        if (getTourJoueur().equals("Noir")) { // SI le joueur noir joue
            // Boucle qui verifie ver la gauche
            for (int i = 1; i < 8; i++) {
                if (c - i < 0) { // Cas où on arrive a la fin de la matrice
                    break;
                }
                if (grille[l][c - i] == '.') { // Cas ou on a pas de pion de couleur opposé
                    break;
                }
                if (grille[l][c - i] == 'N') { // Cas où on revient sur un pion de notre couleur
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
                if (grille[l][c + i] == 'N') { // Cas où on revient sur un pion de notre couleur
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
                if (grille[l + i][c] == 'N') { // Cas où on revient sur un pion de notre couleur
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
                if (grille[l - i][c] == 'N') { // Cas où on revient sur un pion de notre couleur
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
                if (grille[l - i][c - i] == 'N') { // Cas où on revient sur un pion de notre couleur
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
                if (grille[l - i][c + i] == 'N') { // Cas où on revient sur un pion de notre couleur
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
                if (grille[l + i][c - i] == 'N') { // Cas où on revient sur un pion de notre couleur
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
                if (grille[l + i][c + i] == 'N') { // Cas où on revient sur un pion de notre couleur
                    if (i > 1) return false;//Cas où il y a au moins une pièce adverse
                    else break;
                }
            }
        }

        if (getTourJoueur().equals("Blanc")) { // SI le joueur blanc joue
            // Boucle qui verifie ver la gauche
            for (int i = 1; i < 8; i++) {
                if (c - i < 0) { // Cas où on arrive a la fin de la matrice
                    break;
                }
                if (grille[l][c - i] == '.') { // Cas ou on a pas de pion de couleur opposé
                    break;
                }
                if (grille[l][c - i] == 'B') { // Cas où on revient sur un pion de notre couleur
                    if (i > 1) return false;//Cas où il y a au moins une pièce adverse
                    else break;
                }
            }
            // Boucle qui vérifie vers la droite
            for (int i = 1; i < 8; i++) {
                if (c + i > 7) { // Cas où on arrive a la fin de la matrice
                    break;
                }
                if (grille[l][c + i] == '.') { // Cas ou on a pas de pion de couleur opposé
                    break;
                }
                if (grille[l][c + i] == 'B') { // Cas où on revient sur un pion de notre couleur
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
                if (grille[l + i][c] == 'B') { // Cas où on revient sur un pion de notre couleur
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
                if (grille[l - i][c] == 'B') { // Cas où on revient sur un pion de notre couleur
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
                if (grille[l - i][c - i] == 'B') { // Cas où on revient sur un pion de notre couleur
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
                if (grille[l - i][c + i] == 'B') { // Cas où on revient sur un pion de notre couleur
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
                if (grille[l + i][c - i] == 'B') { // Cas où on revient sur un pion de notre couleur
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
                if (grille[l + i][c + i] == 'B') { // Cas où on revient sur un pion de notre couleur
                    if (i > 1) return false;//Cas où il y a au moins une pièce adverse
                    else break;
                }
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
                    CoupsPossibles[this.nbCoupsPossibles][0] = l;
                    CoupsPossibles[this.nbCoupsPossibles][1] = c;
                    nbCoupsPossibles++;
                }
            }
        }
    }

    /**
     * Calcul les coups possible et les renvoie
     * @return tableau 2D des coups possibles
     */
    public int[][] getCoupsPossibles() {
        calculCoupPossibles();
        return CoupsPossibles;

    }

    }


