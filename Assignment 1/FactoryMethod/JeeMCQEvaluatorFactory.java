package FactoryMethod;
import FactoryMethod.jeeLib.JEE_mcq_eval;
public class JeeMCQEvaluatorFactory extends ExamFactory{
    public ExamEvaluator createEvaluator(){
        return new JEE_mcq_eval();
    }
}