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
        jeu.modifGrille(2,4);
        jeu.modifGrille(5,3);
        affichage.Afficher(jeu.getGrille());
    }

    @Test
    void testCoupsPossible(){
        Jeu jeu = new Jeu();
        Affichage affichage = new Affichage();
        affichage.Afficher(jeu.getGrille());
        System.out.println(jeu.getTourJoueur());
        affichage.Afficher(jeu.getGrille());
        System.out.println(Arrays.deepToString(jeu.getCoupsPossibles()));
    }
    @Test
    void testSwitch(){
        Jeu jeu = new Jeu();
        Affichage affichage = new Affichage();
        affichage.Afficher(jeu.getGrille());
        jeu.modifGrille(2,3);
        affichage.Afficher(jeu.getGrille());
        System.out.println(jeu.getTourJoueur());

        System.out.println(Arrays.deepToString(jeu.getCoupsPossibles()));


    }

}