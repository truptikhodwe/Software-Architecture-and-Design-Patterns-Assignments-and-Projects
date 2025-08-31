package FactoryMethod.jeeLib;
import FactoryMethod.ExamEvaluator;
public class JEE_fillin_eval implements ExamEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per JEE Fill in question.");
    }
}