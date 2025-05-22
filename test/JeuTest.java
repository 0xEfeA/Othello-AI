import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class JeuTest {

    @Test
    void testAffichage() {
        Jeu jeu = new Jeu();
        Affichage affichage = new Affichage();
        affichage.Afficher(jeu.getGrille());
    }
    @Test
    void testModif(){
        Jeu jeu = new Jeu();
        Affichage affichage = new Affichage();
        affichage.Afficher(jeu.getGrille());
        jeu.modifGrille(2,3);
        jeu.modifGrille(3,4);
        affichage.Afficher(jeu.getGrille());
    }

    @Test
    void testCoupsPossible(){
        Jeu jeu = new Jeu();
        Affichage affichage = new Affichage();
        affichage.Afficher(jeu.getGrille());
        System.out.println(jeu.getTourJoueur());
        jeu.afficherCoupPossible();
        affichage.Afficher(jeu.getGrille());
    }

    @Test
    void testCoupsPossible2(){
        Jeu jeu = new Jeu();
        Affichage affichage = new Affichage();
        jeu.modifGrille(3,2);
        affichage.Afficher(jeu.getGrille());
        System.out.println(jeu.getTourJoueur());
        jeu.afficherCoupPossible();
        affichage.Afficher(jeu.getGrille());
    }
    @Test
    void testSwitch(){
        Jeu jeu = new Jeu();
        Affichage affichage = new Affichage();
        affichage.Afficher(jeu.getGrille());
        jeu.modifGrille(2,3);
        affichage.Afficher(jeu.getGrille());
        System.out.println(jeu.getTourJoueur());

        jeu.afficherCoupPossible();

    }
    @Test
    void testChangementjoueur(){
        Jeu jeu = new Jeu();
        Affichage affichage = new Affichage();
        affichage.Afficher(jeu.getGrille());
        System.out.println(jeu.getTourJoueur());
        jeu.modifGrille(2,3);
        affichage.Afficher(jeu.getGrille());
        System.out.println(jeu.getTourJoueur());
        jeu.modifGrille(2,2);
    affichage.Afficher(jeu.getGrille());
    }

    @Test
    void testMinmax(){
        Jeu jeu = new Jeu();
        Affichage affichage = new Affichage();
        affichage.Afficher(jeu.getGrille());
        char[][] sortieMinmax = jeu.minimax(jeu.getGrille(),4);
        affichage.Afficher(sortieMinmax);
    }

}