public class Joueur {
    private char name;
    private boolean noir;
    private boolean blanc;

    public void Joueur(char nom){
        this.name= nom;
        this.noir = false;
        this.blanc = false;
    }

    public char getName() {
        return name;
    }
}
