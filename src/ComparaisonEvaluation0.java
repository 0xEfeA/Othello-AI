public class ComparaisonEvaluation0 {

    public ComparaisonEvaluation0() {

    }
    private  int simualtionIa(Eval0 iaNoire,Eval0 iaBlanche , int profondeur){

        Jeu j = new Jeu(iaNoire,iaBlanche,profondeur);
        while (!j.jeuTermine()){
            j.jouerIa();
        }
        int scorenoir = j.getGrille().getNombreDeCasesNoir();
        int scoreBlanche = j.getGrille().getNombreDeCaseBlanc();
        if (scorenoir > scoreBlanche){
            return 1;
        }
        if (scorenoir < scoreBlanche){
            return -1;
        }else {
            return 0;
        }

    }
    public  int comparaison(Eval0 ianoir,Eval0 iablanc,int profondeur){
        int result1 = simualtionIa(ianoir,iablanc,profondeur);
        int result2 = simualtionIa(iablanc,ianoir,profondeur);
        if (result1 >0 && result2 > 0){
            return 1;
        }
        if (result1 < 0 && result2 < 0){
            return -1;
        }
        return 0;
    }

    public void comparaisonParProfondeur(Eval0 ianoir,Eval0 iablanc,int profondeur){
        int total = 0;
        for (int i = 1;i <= profondeur;i++){
            total += comparaison(ianoir,iablanc,profondeur);

        }
        if( total == 0 ){
            System.out.println("Match nul entre "+ ianoir +"et "+iablanc);
        }if( total > 0 ){
            System.out.println("Victoire de "+ianoir.getNom()+" et score final "+total);
        }else {
            System.out.println("Victoire de "+iablanc.getNom()+" et score final "+total);
        }
    }



}
