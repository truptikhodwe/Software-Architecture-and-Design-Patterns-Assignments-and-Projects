package FactoryMethod;
import FactoryMethod.jeeLib.JEE_fillin_eval;
public class JeeFillinEvaluatorFactory extends ExamFactory{
    public ExamEvaluator createEvaluator(){
        return new JEE_fillin_eval();
    }
}