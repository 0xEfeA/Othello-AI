public class JoueurBlanc extends Joueur {
    public JoueurBlanc() {
        super('B', false);
    }

    // Copy constructor
    public JoueurBlanc(JoueurBlanc autre) {
        super(autre);
    }
}