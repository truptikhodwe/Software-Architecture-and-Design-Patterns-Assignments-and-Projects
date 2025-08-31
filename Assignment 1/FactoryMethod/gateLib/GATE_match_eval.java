package FactoryMethod.gateLib;
import FactoryMethod.ExamEvaluator;
public class GATE_match_eval implements ExamEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per GATE Match question.");
    }
}