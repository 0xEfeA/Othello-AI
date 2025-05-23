import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Jeu jeu = new Jeu();
        //jeu.afficherGrilleDuJeu();
        Scanner scanner = new Scanner(System.in); //Pour récupérer les coups joués

        /**
         * ancienneFichiers.Jeu à 2 joueurs
         */
        while(true){
            ArrayList<int[]> coups = jeu.getCoupsPossibles();
            if(coups.isEmpty()){//Quitte le jeu quand plus de successeurs
                break;
            }
            System.out.println("--------------Plateau de ancienneFichiers.Jeu--------------------");
            jeu.afficherGrilleDuJeu();
            System.out.println("--------------Coup possibles-----------------");

            jeu.afficherCoupPossible();
            System.out.println();

            System.out.println("Tour de "+jeu.getTourJoueur());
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
        System.out.println("Score blanc : "+jeu.getScoreBlanc()+"| Score noir : "+jeu.getScoreNoir());
        if(jeu.getScoreNoir() > jeu.getScoreBlanc()){
            System.out.println("Victoire du joueur noir");
        }else {System.out.println("Victoire du joueur blanc");
        }
        scanner.close();
    }

}
