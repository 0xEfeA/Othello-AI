import java.util.ArrayList;

public class Jeu {
    private Etat grille = new Etat(); ;
    private Joueur noir;
    private Joueur blanc;
    private ArrayList<int[]> CoupsPossibles;
    private int scoreNoir ;
    private int scoreBlanc;

    /**
     * Constructeur
     */
    public Jeu() {
        initGrille();
        this.noir = new JoueurNoir();
        this.blanc =new JoueurBlanc();
        CoupsPossibles = new ArrayList<>();
        this.scoreNoir = 2;
        this.scoreBlanc = 2;
    }

    /**
     * Function pour afficher le grille
     */
    public void afficherGrilleDuJeu(){
        grille.afficherEtat();
    }

    public Etat getGrille() {
        return grille;
    }

    public Joueur getNoir() {
        return noir;
    }

    public Joueur getBlanc() {
        return blanc;
    }

    /**
     * Function pour initialiser le grille
     */
    private void initGrille(){
        grille.modifEtat(3,3,'B');
        grille.modifEtat(3,4,'N');
        grille.modifEtat(4,3,'N');
        grille.modifEtat(4,4,'B');
    }

    /**
     * Function pour modifier une case du grille
     */
    public void modifGrille(int ligne,int column){
        if (estIllicite(ligne, column)) { // Cas où on veut joueur un coup illicite
            return;
        }
        char caractere= getTourJoueur();
        grille.modifEtat(ligne, column, caractere);
        switchPion(ligne, column);
        switchTour(); //switch tour du joueur
    }

    /**
     * Function pour determiner si un cas est vide ou pas
     */
    public boolean estCaseVide(int l, int c) {
        return grille.getEtat()[l][c] == '.';
    }

    /**
     * Vérifie si un coup est non valide selon le joueur courant.
     * Retourne true si le coup est illicite, false sinon.
     */
    public boolean estIllicite(int l, int c) {
        // Case hors matrice ou déjà occupée
        if (l < 0 || l >= 8 || c < 0 || c >= 8 || !estCaseVide(l, c)) {
            return true;
        }

        char couleur = (getTourJoueur() == 'N') ? 'N' : 'B';
        char adversaire = (couleur == 'N') ? 'B' : 'N';

        // Gauche
        for (int i = 1; i < 8; i++) {
            if (c - i < 0) break;  // Cas où on arrive a la fin de la matrice
            char curr = grille.getEtat()[l][c - i];
            if (i == 1 && curr != adversaire) break;
            if (curr == '.') break;  // cas ou on a pas de pion de couleur opposé
            if (curr == couleur) {  // cas où on revient sur un pion de notre couleur
                if (i > 1) return false; //Cas où il y a au moins une pièce adverse
                else break;
            }
        }

        // Droite
        for (int i = 1; i < 8; i++) {
            if (c + i > 7) break;
            char curr = grille.getEtat()[l][c + i];
            if (i == 1 && curr != adversaire) break;
            if (curr == '.') break;
            if (curr == couleur) {
                if (i > 1) return false;
                else break;
            }
        }

        // Bas
        for (int i = 1; i < 8; i++) {
            if (l + i > 7) break;
            char curr = grille.getEtat()[l + i][c];
            if (i == 1 && curr != adversaire) break;
            if (curr == '.') break;
            if (curr == couleur) {
                if (i > 1) return false;
                else break;
            }
        }

        // Haut
        for (int i = 1; i < 8; i++) {
            if (l - i < 0) break;
            char curr = grille.getEtat()[l - i][c];
            if (i == 1 && curr != adversaire) break;
            if (curr == '.') break;
            if (curr == couleur) {
                if (i > 1) return false;
                else break;
            }
        }

        // Haut à gauche
        for (int i = 1; i < 8; i++) {
            if (l - i < 0 || c - i < 0) break;
            char curr = grille.getEtat()[l - i][c - i];
            if (i == 1 && curr != adversaire) break;
            if (curr == '.') break;
            if (curr == couleur) {
                if (i > 1) return false;
                else break;
            }
        }

        // Haut à droite
        for (int i = 1; i < 8; i++) {
            if (l - i < 0 || c + i > 7) break;
            char curr = grille.getEtat()[l - i][c + i];
            if (i == 1 && curr != adversaire) break;
            if (curr == '.') break;
            if (curr == couleur) {
                if (i > 1) return false;
                else break;
            }
        }

        // Bas à gauche
        for (int i = 1; i < 8; i++) {
            if (l + i > 7 || c - i < 0) break;
            char curr = grille.getEtat()[l + i][c - i];
            if (i == 1 && curr != adversaire) break;
            if (curr == '.') break;
            if (curr == couleur) {
                if (i > 1) return false;
                else break;
            }
        }

        // Bas à droite
        for (int i = 1; i < 8; i++) {
            if (l + i > 7 || c + i > 7) break;
            char curr = grille.getEtat()[l + i][c + i];
            if (i == 1 && curr != adversaire) break;
            if (curr == '.') break;
            if (curr == couleur) {
                if (i > 1) return false;
                else break;
            }
        }

        return true;
    }


    /**
     * Change les pions adverses encerclés par le pion placé en (l, c)
     * selon la règle d'encerclement simple (un pion adverse adjacent
     * suivi par un pion du joueur courant dans la même direction).
     */
    public void switchPion(int l, int c) {
        char joueur;
        char adversaire;
        if (getTourJoueur() == 'N') {
            joueur = 'N';
            adversaire = 'B';
        } else {
            joueur = 'B';
            adversaire = 'N';
        }

        ArrayList<int[]> aSwitcher = new ArrayList<>();

        // Gauche
        for (int i = 1; i < 8; i++) {
            int col = c - i;
            if (col < 0) break;
            if (grille.getEtat()[l][col] == adversaire) {
                aSwitcher.add(new int[]{l, col});
            } else if (grille.getEtat()[l][col] == joueur) {
                for (int[] p : aSwitcher) grille.modifEtat(p[0], p[1], joueur);
                break;
            } else break;
        }
        aSwitcher.clear();

        // Droite
        for (int i = 1; i < 8; i++) {
            int col = c + i;
            if (col > 7) break;
            if (grille.getEtat()[l][col] == adversaire) {
                aSwitcher.add(new int[]{l, col});
            } else if (grille.getEtat()[l][col] == joueur) {
                for (int[] p : aSwitcher) grille.modifEtat(p[0], p[1], joueur);
                break;
            } else break;
        }
        aSwitcher.clear();

        // Haut
        for (int i = 1; i < 8; i++) {
            int row = l - i;
            if (row < 0) break;
            if (grille.getEtat()[row][c] == adversaire) {
                aSwitcher.add(new int[]{row, c});
            } else if (grille.getEtat()[row][c] == joueur) {
                for (int[] p : aSwitcher) grille.modifEtat(p[0], p[1], joueur);
                break;
            } else break;
        }
        aSwitcher.clear();

        // Bas
        for (int i = 1; i < 8; i++) {
            int row = l + i;
            if (row > 7) break;
            if (grille.getEtat()[row][c] == adversaire) {
                aSwitcher.add(new int[]{row, c});
            } else if (grille.getEtat()[row][c] == joueur) {
                for (int[] p : aSwitcher) grille.modifEtat(p[0], p[1], joueur);
                break;
            } else break;
        }
        aSwitcher.clear();

        // Haut àGauche
        for (int i = 1; i < 8; i++) {
            int row = l - i;
            int col = c - i;
            if (row < 0 || col < 0) break;
            if (grille.getEtat()[row][col] == adversaire) {
                aSwitcher.add(new int[]{row, col});
            } else if (grille.getEtat()[row][col] == joueur) {
                for (int[] p : aSwitcher) grille.modifEtat(p[0], p[1], joueur);
                break;
            } else break;
        }
        aSwitcher.clear();

        // Haut à Droite
        for (int i = 1; i < 8; i++) {
            int row = l - i;
            int col = c + i;
            if (row < 0 || col > 7) break;
            if (grille.getEtat()[row][col] == adversaire) {
                aSwitcher.add(new int[]{row, col});
            } else if (grille.getEtat()[row][col] == joueur) {
                for (int[] p : aSwitcher) grille.modifEtat(p[0], p[1], joueur);
                break;
            } else break;
        }
        aSwitcher.clear();

        // Bas à Gauche
        for (int i = 1; i < 8; i++) {
            int row = l + i;
            int col = c - i;
            if (row > 7 || col < 0) break;
            if (grille.getEtat()[row][col] == adversaire) {
                aSwitcher.add(new int[]{row, col});
            } else if (grille.getEtat()[row][col] == joueur) {
                for (int[] p : aSwitcher) grille.modifEtat(p[0], p[1], joueur);
                break;
            } else break;
        }
        aSwitcher.clear();

        // Bas à Droite
        for (int i = 1; i < 8; i++) {
            int row = l + i;
            int col = c + i;
            if (row > 7 || col > 7) break;
            if (grille.getEtat()[row][col] == adversaire) {
                aSwitcher.add(new int[]{row, col});
            } else if (grille.getEtat()[row][col] == joueur) {
                for (int[] p : aSwitcher) grille.modifEtat(p[0], p[1], joueur);
                break;
            } else break;
        }
    }



    /**
     * Parcours toute la matrice stock tous les coups possibles pour le joueur actuel
     *sous la forme d'un couple 2D (l,c)
     */
    private void calculCoupPossibles(){
        CoupsPossibles.clear();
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
        calculCoupPossibles();
        return CoupsPossibles.size();
    }

    /**
     * calcul le score du joueur noir
     * @return
     */
    public void calculScoreNoir(){
        int score = 0;
        for (int l=0; l<8; l++){
            for (int c=0; c<8; c++){
                if(grille.getEtat()[l][c] == 'N'){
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
                if(grille.getEtat()[l][c] == 'B'){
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
     * Fonction pour avoir le joueur qui jour(son tour)
     * @return
     */
    public char getTourJoueur() {
        if(noir.isJoueurQuiJoue()){
            return 'N';
        }
        else{
            return 'B';
        }
    }

    /**
     * Fonction pour changer le tour du joueur.
     * Inverse les états de isJoueurQuiJoue() pour noir et blanc.
     */
    private void switchTour() {
        if (noir.isJoueurQuiJoue()) {
            noir.setJoueurQuiJoue(false);
            blanc.setJoueurQuiJoue(true);
        } else if (blanc.isJoueurQuiJoue()) {
            blanc.setJoueurQuiJoue(false);
            noir.setJoueurQuiJoue(true);
        }
    }



}
