package FactoryMethod.bitsatlib;
import FactoryMethod.ExamEvaluator;

public class BITSAT_essay_eval implements ExamEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per BITSAT essay question.");
    }
}