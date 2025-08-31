package AbstractFactory.jeeLib;
import AbstractFactory.ExamEvaluator;

public class JEE_match_eval implements ExamEvaluator {
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per JEE Match the following question.");
    }
    
}
