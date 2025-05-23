import ancienneFichiers.Affichage;
import ancienneFichiers.JeuOld;
import org.junit.jupiter.api.Test;

class JeuOldTest {

    @Test
    void testAffichage() {
        JeuOld jeuOld = new JeuOld();
        Affichage affichage = new Affichage();
        affichage.Afficher(jeuOld.getGrille());
    }
    @Test
    void testModif(){
        JeuOld jeuOld = new JeuOld();
        Affichage affichage = new Affichage();
        affichage.Afficher(jeuOld.getGrille());
        jeuOld.modifGrille(2,3);
        jeuOld.modifGrille(3,4);
        affichage.Afficher(jeuOld.getGrille());
    }

    @Test
    void testCoupsPossible(){
        JeuOld jeuOld = new JeuOld();
        Affichage affichage = new Affichage();
        affichage.Afficher(jeuOld.getGrille());
        System.out.println(jeuOld.getTourJoueur());
        jeuOld.afficherCoupPossible();
        affichage.Afficher(jeuOld.getGrille());
    }

    @Test
    void testCoupsPossible2(){
        JeuOld jeuOld = new JeuOld();
        Affichage affichage = new Affichage();
        jeuOld.modifGrille(3,2);
        affichage.Afficher(jeuOld.getGrille());
        System.out.println(jeuOld.getTourJoueur());
        jeuOld.afficherCoupPossible();
        affichage.Afficher(jeuOld.getGrille());
    }
    @Test
    void testSwitch(){
        JeuOld jeuOld = new JeuOld();
        Affichage affichage = new Affichage();
        affichage.Afficher(jeuOld.getGrille());
        jeuOld.modifGrille(2,3);
        affichage.Afficher(jeuOld.getGrille());
        System.out.println(jeuOld.getTourJoueur());

        jeuOld.afficherCoupPossible();

    }
    @Test
    void testChangementjoueur(){
        JeuOld jeuOld = new JeuOld();
        Affichage affichage = new Affichage();
        affichage.Afficher(jeuOld.getGrille());
        System.out.println(jeuOld.getTourJoueur());
        jeuOld.modifGrille(2,3);
        affichage.Afficher(jeuOld.getGrille());
        System.out.println(jeuOld.getTourJoueur());
        jeuOld.modifGrille(2,2);
    affichage.Afficher(jeuOld.getGrille());
    }

    @Test
    void testMinmax(){
        JeuOld jeuOld = new JeuOld();
        Affichage affichage = new Affichage();
        affichage.Afficher(jeuOld.getGrille());
        char[][] sortieMinmax = jeuOld.minimax(jeuOld.getGrille(),4);
        affichage.Afficher(sortieMinmax);
    }

}