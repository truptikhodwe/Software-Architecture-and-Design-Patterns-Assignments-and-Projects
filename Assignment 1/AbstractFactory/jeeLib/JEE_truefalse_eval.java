package AbstractFactory.jeeLib;
import AbstractFactory.ExamEvaluator;
public class JEE_truefalse_eval implements ExamEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per JEE True-False question.");
    }
}