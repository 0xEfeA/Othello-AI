import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Jeu jeu = new Jeu();
        //jeu.afficherGrilleDuJeu();
        Scanner scanner = new Scanner(System.in); //Pour récupérer les coups joués

        /**
         * Jeu à 2 joueurs
         */
        while(true){
            ArrayList<int[]> coups = jeu.getCoupsPossibles();
            if(coups.isEmpty()){//Quitte le jeu quand plus de successeurs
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
        }else {System.out.println("Victoire du joueur blanc");
        }
        scanner.close();
    }

}
