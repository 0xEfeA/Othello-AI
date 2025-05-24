public class JoueurNoir extends Joueur {
    public JoueurNoir() {
        super('N', true); // Noir commence
    }

    // Copy constructor
    public JoueurNoir(JoueurNoir autre) {
        super(autre);
    }
}