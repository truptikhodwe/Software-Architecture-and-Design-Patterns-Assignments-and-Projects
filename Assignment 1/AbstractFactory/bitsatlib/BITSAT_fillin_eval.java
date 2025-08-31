package AbstractFactory.bitsatlib;
import AbstractFactory.ExamEvaluator;

public class BITSAT_fillin_eval implements ExamEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per BITSAT Fill-in-the-blank question.");
    }
}
