public class Eval0Successeurs extends Eval0{
    /**
     * Eval0 qui compte le nombre de successuers d'un jouer sur l'etat actuel
     * Si un jouer a plus de successeurs sur l'etat actuel que l'autre,
     * il a plus de possibilités de jouer, donc plus de possiblité de gagné,donc il remporte cette état
     * @param etat l'etat actuel
     * @param joueur le joueur courant
     * @return
     */
    @Override
    public int eval0(Etat etat, Joueur joueur) {
        int nombre_de_successeursj1;
        int nombre_de_successeursj2;

        if (joueur.getNom() == 'N') {
            nombre_de_successeursj1 = etat.getNombreDeSucc();
            nombre_de_successeursj2 = etat.getNombreDeSuccAdv();
            //si on a plus de succesurs que l'autre on a plus de possiblilité de gagner
            return nombre_de_successeursj1 - nombre_de_successeursj2;
        } else {
            nombre_de_successeursj2 = etat.getNombreDeSucc();
            nombre_de_successeursj1 = etat.getNombreDeSuccAdv();
            return nombre_de_successeursj2 - nombre_de_successeursj1;
        }
    }


    @Override
    public String getNom() {
        return "Eval0 Successeurs";
    }
}
