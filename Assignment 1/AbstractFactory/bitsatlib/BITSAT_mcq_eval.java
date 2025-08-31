package AbstractFactory.bitsatlib;
import AbstractFactory.ExamEvaluator;

public class BITSAT_mcq_eval implements ExamEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per BITSAT MCQ question.");
    }
}