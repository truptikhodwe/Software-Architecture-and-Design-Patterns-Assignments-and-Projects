package AbstractFactory.gateLib;
import AbstractFactory.ExamEvaluator;

public class GATE_match_eval implements ExamEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per GATE Match the pairs question.");
    }
}
