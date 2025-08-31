package FactoryMethod;
import FactoryMethod.jeeLib.JEE_match_eval;
public class JeematchEvaluatorFactory extends ExamFactory{
    public ExamEvaluator createEvaluator(){
        return new JEE_match_eval();
    }
}
