import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EtatTest {
    private Etat etat;

    @BeforeEach
    void setUp() {
        etat = new Etat();
    }

    @Test
    void etatInitial() {
        char[][] grille = etat.getEtat();
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                assertEquals('.', grille[i][j], "Expected '.' at position [" + i + "][" + j + "]");
            }
        }
    }

    @Test
    void afficherEtat() {
        assertDoesNotThrow(() -> etat.afficherEtat());
    }

    @Test
    void modifEtat() {
        etat.modifEtat(4, 2, 'N');
        assertEquals('N', etat.getEtat()[4][2]);

        etat.modifEtat(0, 0, 'B');
        assertEquals('B', etat.getEtat()[0][0]);

        assertEquals('.', etat.getEtat()[1][1]);
    }
}
