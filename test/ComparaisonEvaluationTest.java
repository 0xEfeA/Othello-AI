import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ComparaisonEvaluationTest {

    @Test
    void test() {

        Eval0 eval0A = new Eval0Coefficient();
        Eval0 eval0B = new Eval0Naive();
        ComparaisonEvaluation0 comparer = new ComparaisonEvaluation0();
        comparer.comparaisonParProfondeur(eval0B,  eval0A,8);

    }

}