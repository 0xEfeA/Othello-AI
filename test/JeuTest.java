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
        jeu.modifGrille('B',0,0);
        jeu.modifGrille('B',3,4);
        affichage.Afficher(jeu.getGrille());
    }

    @Test
    void testCoupsPossible(){
        Jeu jeu = new Jeu();
        Affichage affichage = new Affichage();
        affichage.Afficher(jeu.getGrille());
        System.out.println(jeu.getTourJoueur());
        System.out.println(Arrays.deepToString(jeu.getCoupsPossibles()));
    }


}