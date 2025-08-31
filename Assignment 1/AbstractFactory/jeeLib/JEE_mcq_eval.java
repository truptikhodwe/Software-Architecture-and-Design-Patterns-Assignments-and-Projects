package AbstractFactory.jeeLib;
import AbstractFactory.ExamEvaluator;
public class JEE_mcq_eval implements ExamEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per JEE MCQ question.");
    }
}