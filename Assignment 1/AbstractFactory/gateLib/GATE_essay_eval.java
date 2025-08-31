package AbstractFactory.gateLib;
import AbstractFactory.ExamEvaluator;

public class GATE_essay_eval implements ExamEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per GATE Essay question.");
    }
}