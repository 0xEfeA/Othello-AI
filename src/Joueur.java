public abstract class Joueur {
    protected boolean joueurQuiJoue;
    protected char nom; //N & B

    public Joueur(char nom, boolean joueurQuiJoue) {
        this.nom = nom;
        this.joueurQuiJoue = joueurQuiJoue;
    }

    public Joueur(Joueur autre) {
        this.nom = autre.nom;
        this.joueurQuiJoue = autre.joueurQuiJoue;
    }


    public boolean isJoueurQuiJoue() {
        return joueurQuiJoue;
    }

    public void setJoueurQuiJoue(boolean joueurQuiJoue) {
        this.joueurQuiJoue = joueurQuiJoue;
    }

    public char getNom() {
        return nom;
    }
}


