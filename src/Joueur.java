 public abstract class Joueur {
    protected String name;
    protected Jeu jeu;

    public Joueur(String name,Jeu jeu) {
        this.name = name;
        this.jeu=jeu;
    }

    public String getName() {
        return name;
    }
}
