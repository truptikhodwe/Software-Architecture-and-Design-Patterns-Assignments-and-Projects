package FactoryMethod.bitsatlib;
import FactoryMethod.ExamEvaluator;

public class BITSAT_truefalse_eval implements ExamEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per BITSAT True-False question.");
    }
    
}
