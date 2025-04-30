import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JeuTest {

    @Test
    void testAffichage() {
        Jeu jeu = new Jeu();
        Affichage affichage = new Affichage();
        affichage.Afficher(jeu.getGrille());
    }


}