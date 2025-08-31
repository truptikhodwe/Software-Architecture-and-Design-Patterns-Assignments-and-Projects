package AbstractFactory.gateLib;
import AbstractFactory.ExamEvaluator;

public class GATE_fillin_eval implements ExamEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per GATE FillIn question.");
    }
}