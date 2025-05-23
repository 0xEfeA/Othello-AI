package ancienneFichiers;

import java.util.ArrayList;
import java.util.Scanner;

public class MainOld {
    public static void main(String[] args) {
        JeuOld jeuOld = new JeuOld();
        Affichage affichage = new Affichage();
        Scanner scanner = new Scanner(System.in); //Pour récupérer les coups joués

        /**
         * ancienneFichiers.Jeu à 2 joueurs
         */
        while(true){
            ArrayList<int[]> coups = jeuOld.getCoupsPossibles();
            if(coups.isEmpty()){//Quitte le jeu quand plus de successeurs
                break;
            }
            System.out.println("--------------Plateau de ancienneFichiers.Jeu--------------------");
            affichage.Afficher(jeuOld.getGrille());
            System.out.println("--------------Coup possibles-----------------");

            jeuOld.afficherCoupPossible();
            System.out.println();

            System.out.println("Tour de "+ jeuOld.getTourJoueur());
            System.out.println("Entrez une ligne");
            int ligne = scanner.nextInt();
            System.out.println("Entrez une colonne");
            int colonne = scanner.nextInt();
            if(jeuOld.estIllicite(ligne, colonne)){
                System.out.println("Le coup joué est illicite! Réessayer!");
                continue;
            }
            jeuOld.modifGrille(ligne, colonne);


        }
        System.out.println("--------------Score du jeu-----------------");
        System.out.println("Score blanc : "+ jeuOld.getScoreBlanc()+"| Score noir : "+ jeuOld.getScoreNoir());
        if(jeuOld.getScoreNoir() > jeuOld.getScoreBlanc()){
            System.out.println("Victoire du joueur noir");
        }else {System.out.println("Victoire du joueur blanc");
        }
        scanner.close();
    }
}
