package FactoryMethod;
import FactoryMethod.jeeLib.JEE_essay_eval;
public class JeeEssayEvaluatorFactory extends ExamFactory{
    public ExamEvaluator createEvaluator(){
        return new JEE_essay_eval();
    }
}