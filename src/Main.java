import java.util.ArrayList;
import java.util.Scanner;
import java.time.*;
public class Main {

    /**
     * Jeu entre deux humaines
     * une assister par L'IA (le jouer noir)
     */
    public static void jeuEntreDeuxHumaines(){
        Jeu jeu = new Jeu();
        //jeu.afficherGrilleDuJeu();
        Scanner scanner = new Scanner(System.in);

        while(true){
            ArrayList<int[]> coups = jeu.getCoupsPossibles();
            if(coups.isEmpty()){ // Quitte le jeu quand plus de successeurs
                break;
            }
            System.out.println("--------------Plateau de Jeu--------------------");
            jeu.afficherGrilleDuJeu();
            System.out.println("--------------Coup possibles-----------------");

            jeu.afficherCoupPossible();
            System.out.println();

            System.out.println("Tour de "+jeu.getTourJoueur());

            long startTime = System.nanoTime(); // Start timer
            jeu.afficherBestCoup();
            long endTime = System.nanoTime(); // End timer
            long duration = endTime - startTime; // Duration in nanoseconds
            System.out.println("Temps de calcul(sans elagage): " + (duration / 1_000_000) + " milliseconds");

            long startTime2 = System.nanoTime(); // Start timer
            jeu.afficherBestCoupAvecElagage();
            long endTime2 = System.nanoTime(); // End timer
            long duration2 = endTime2 - startTime2; // Duration in nanoseconds
            System.out.println("Temps de calcul(avec elagage): " + (duration2 / 1_000_000) + " milliseconds");

            System.out.println("Entrez une ligne");
            int ligne = scanner.nextInt();
            System.out.println("Entrez une colonne");
            int colonne = scanner.nextInt();
            if(jeu.estIllicite(ligne, colonne)){
                System.out.println("Le coup joué est illicite! Réessayer!");
                continue;
            }
            jeu.modifGrille(ligne, colonne);
        }
        System.out.println("--------------Score du jeu-----------------");
        System.out.println("Score blanc : "+jeu.getGrille().getNombreDeCaseBlanc()+"| Score noir : "+jeu.getGrille().getNombreDeCasesNoir());
        if(jeu.getGrille().getNombreDeCasesNoir() > jeu.getGrille().getNombreDeCaseBlanc()){
            System.out.println("Victoire du joueur noir");
        }else {
            System.out.println("Victoire du joueur blanc");
        }
        scanner.close();
    }


    /**
     * Jeu entre humaine et machine
     *  L'IA est autonome
     */
    public static void jeuEntreHumaineEtMachine(){
        Jeu jeu = new Jeu();
        Scanner scanner = new Scanner(System.in);

        int row = -1 ;
        int column = -1;

        while(true) {
            ArrayList<int[]> coups = jeu.getCoupsPossibles();
            if (coups.isEmpty()) { // Quitte le jeu quand plus de successeurs
                break;
            }
            boolean estTourIA = (jeu.getTourJoueur() == 'N');

            if (estTourIA) {
                int[] mainIA = jeu.minimax(4);
                if (jeu.estIllicite(mainIA[0], mainIA[1])) {
                    continue;
                }

                row = mainIA[0];
                column= mainIA[1];

                jeu.modifGrille(mainIA[0], mainIA[1]);

            } else {
                System.out.println("--------------Plateau de Jeu--------------------");
                jeu.afficherGrilleDuJeu();

                System.out.println();
                System.out.println("L'IA a joué: (" + row + "," + column + ")");
                System.out.println("C'EST A VOUS");


                System.out.println("--------------Coup possibles-----------------");

                jeu.afficherCoupPossible();
                System.out.println();

                System.out.println("Vous utiliser le Pion: " + jeu.getTourJoueur());

                System.out.println("Entrez une ligne");
                int ligne = scanner.nextInt();
                System.out.println("Entrez une colonne");
                int colonne = scanner.nextInt();
                if (jeu.estIllicite(ligne, colonne)) {
                    System.out.println("Le coup joué est illicite! Réessayer!");
                    continue;
                }
                jeu.modifGrille(ligne, colonne);
            }
        }
        System.out.println("--------------Score du jeu-----------------");
        System.out.println("Score blanc : " + jeu.getGrille().getNombreDeCaseBlanc() + "| Score noir : " + jeu.getGrille().getNombreDeCasesNoir());
        if (jeu.getGrille().getNombreDeCasesNoir() > jeu.getGrille().getNombreDeCaseBlanc()) {
            System.out.println("Victoire du L'IA");
        } else {
            System.out.println("BRAVO VOUS AVEZ GAGNE !!!");
        }
        scanner.close();
    }


    /**
     * Jeu entre deux machines
     *  L'IA est autonome
     */
    public static void jeuEntreDeuxMachines(){

        Eval0 eval0Noir = new Eval0Naive();
        Eval0 eval0Blanc = new Eval0Naive();
        Jeu jeu = new Jeu(eval0Noir,eval0Blanc,4);
        int row = -1 ;
        int column = -1;

        while(true) {
            ArrayList<int[]> coups = jeu.getCoupsPossibles();
            if (coups.isEmpty()) { // Quitte le jeu quand plus de successeurs
                break;
            }
            boolean estTourIA1 = (jeu.getTourJoueur() == 'N');


            if (estTourIA1) {
                System.out.println();
                Instant debut = Instant.now();
                int[] mainIA = jeu.minimax_avec_elagage(1);
                Instant fin = Instant.now();
                Duration tempsCalcul = Duration.between(debut, fin);
                System.out.println("Temps de calcul ia joueur noir : "+tempsCalcul.toMillis()+" ms");
                if (jeu.estIllicite(mainIA[0], mainIA[1])) {
                    continue;
                }

                row = mainIA[0];
                column= mainIA[1];

                System.out.println("--------------Coup possibles-----------------");

                jeu.afficherCoupPossible();
                System.out.println();
                jeu.modifGrille(mainIA[0], mainIA[1]);

                try {
                    Thread.sleep(2000); // Sleep for 2000 milliseconds = 2 seconds
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }


                System.out.println("L'IA1 a joué: (" + row + "," + column + ")");

                System.out.println();
                System.out.println("--------------Plateau de Jeu--------------------");
                jeu.afficherGrilleDuJeu();

            } else {
                System.out.println();
                Instant debut = Instant.now();
                int[] mainIA = jeu.minimax_avec_elagage(5);
                Instant fin = Instant.now();
                Duration tempsCalcul = Duration.between(debut, fin);
                System.out.println("temps de calcul ia blanc :" + tempsCalcul.toMillis()+" ms");
                if (jeu.estIllicite(mainIA[0], mainIA[1])) {
                    continue;
                }

                row = mainIA[0];
                column= mainIA[1];

                System.out.println("--------------Coup possibles-----------------");

                jeu.afficherCoupPossible();
                System.out.println();

                jeu.modifGrille(mainIA[0], mainIA[1]);
                try {
                    Thread.sleep(2000); // Sleep for 2000 milliseconds = 2 seconds
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                System.out.println("L'IA2 a joué: (" + row + "," + column + ")");
                System.out.println();
                System.out.println("--------------Plateau de Jeu--------------------");
                jeu.afficherGrilleDuJeu();
            }
        }
        System.out.println("--------------Score du jeu-----------------");
        System.out.println("Score blanc : " + jeu.getGrille().getNombreDeCaseBlanc() + "| Score noir : " + jeu.getGrille().getNombreDeCasesNoir());
        if (jeu.getGrille().getNombreDeCasesNoir() > jeu.getGrille().getNombreDeCaseBlanc()) {
            System.out.println("Victoire du L'IA noir");
        } else {
            System.out.println("Victoire du L'IA blanc");
        }
    }

    public static void main(String[] args) {
        //jeuEntreDeuxHumaines();
        //jeuEntreHumaineEtMachine();
        jeuEntreDeuxMachines();
    }

}
