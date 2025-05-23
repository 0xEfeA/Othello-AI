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
        // verifie si la case est en dehors de la grille ou déjà occupée
        if (l < 0 || l >= 8 || c < 0 || c >= 8 || !estCaseVide(l, c)) {
            return true; // Coup illicite
        }

        // détermine le pion du joueur courant
        char joueurCourant;
        if (noir.isJoueurQuiJoue()) {
            joueurCourant = 'N';
        } else if (blanc.isJoueurQuiJoue()) {
            joueurCourant = 'B';
        } else {
            // Cas ou aucun joueur ne joue
            return true;
        }

        // détermine le pion de l'adversaire
        char adversaire = (joueurCourant == 'N') ? 'B' : 'N';

        // Toutes les 8 directions possibles autour d'une case
        int[][] directions = {
                {-1, -1}, //haut-gauche
                {-1,  0}, //haut
                {-1,  1}, //haut-droite
                { 0, -1}, //gauche
                { 0,  1}, //droite
                { 1, -1}, //bas-gauche
                { 1,  0}, //bas
                { 1,  1}  //bas-droite
        };

        // parcours de chaque direction
        for (int[] dir : directions) {
            int dx = dir[0];
            int dy = dir[1];

            //première case dans la direction (doit contenir un pion adverse)
            int x1 = l + dx;
            int y1 = c + dy;

            //deuxième case dans la même direction (doit contenir un pion du joueur courant)
            int x2 = x1 + dx;
            int y2 = y1 + dy;

            //vérifie que les deux cases sont bien dans la grille
            if (x1 >= 0 && x1 < 8 && y1 >= 0 && y1 < 8 && x2 >= 0 && x2 < 8 && y2 >= 0 && y2 < 8) {
                //lire le contenu des deux cases
                char case1 = grille.getEtat()[x1][y1]; // case adjacente
                char case2 = grille.getEtat()[x2][y2]; // case après

                // Vérifie l'encerclement cad adversaire suivi par joueur courant
                if (case1 == adversaire && case2 == joueurCourant) {
                    return false; // Coup valide car un pion adverse est encerclé
                }
            }
        }

        // Si aucune direction ne permet un encerclement, le coup est illicite
        return true;
    }

    /**
     * Change les pions adverses encerclés par le pion placé en (l, c)
     * selon la règle d'encerclement simple (un pion adverse adjacent
     * suivi par un pion du joueur courant dans la même direction).
     */
    public void switchPion(int l, int c) {
        char joueurCourant;
        if (noir.isJoueurQuiJoue()) {
            joueurCourant = 'N';
        } else if (blanc.isJoueurQuiJoue()) {
            joueurCourant = 'B';
        } else {
            return;
        }

        char adversaire = (joueurCourant == 'N') ? 'B' : 'N';

        //toutes les directions autour de la case
        int[][] directions = {
                {-1, -1},
                {-1,  0},
                {-1,  1},
                { 0, -1},
                { 0,  1},
                { 1, -1},
                { 1,  0},
                { 1,  1}
        };

        //parcours de chaque direction
        for (int[] dir : directions) {
            int dx = dir[0];
            int dy = dir[1];

            int x1 = l + dx;
            int y1 = c + dy;
            int x2 = x1 + dx;
            int y2 = y1 + dy;

            //vérifie que les deux cases sont valides dans la grille
            if (x1 >= 0 && x1 < 8 && y1 >= 0 && y1 < 8 &&
                    x2 >= 0 && x2 < 8 && y2 >= 0 && y2 < 8) {

                char case1 = grille.getEtat()[x1][y1];
                char case2 = grille.getEtat()[x2][y2];

                if (case1 == adversaire && case2 == joueurCourant) {
                    grille.modifEtat(x1,y1,joueurCourant);    // remplace le pion adverse adjacent par celui du joueur courant
                }
            }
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
