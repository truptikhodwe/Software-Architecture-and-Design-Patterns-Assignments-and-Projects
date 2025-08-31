package FactoryMethod.gateLib;
import FactoryMethod.ExamEvaluator;
public class GATE_fillin_eval implements ExamEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per GATE FillIn question.");
    }
}