package FactoryMethod;
import FactoryMethod.jeeLib.JEE_truefalse_eval;
public class JeeTrueFalseEvaluatorFactory extends ExamFactory{
    public ExamEvaluator createEvaluator(){
        return new JEE_truefalse_eval();
    }
}