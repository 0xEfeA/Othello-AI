import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ComparaisonEvaluationTest {

    @Test
    void test() {

        Eval0 eval0A = new Eval0Naive();
        Eval0 eval0B = new Eval0Naive();
        ComparaisonEvaluation0 comparer = new ComparaisonEvaluation0();
       int gagnant=  comparer.comparaison(eval0A,eval0B,4);
        if(gagnant==0){
            System.out.println("Match Nul");
        } else if (gagnant==-1) {
            System.out.println("Eval0B gagnant" );
        }else if (gagnant==1) {
            System.out.println("Eval0A gagnant" );
        }

    }

}