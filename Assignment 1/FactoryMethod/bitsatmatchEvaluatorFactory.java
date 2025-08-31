package FactoryMethod;
import FactoryMethod.bitsatlib.BITSAT_match_eval;
public class bitsatmatchEvaluatorFactory extends ExamFactory{
    public ExamEvaluator createEvaluator(){
        return new BITSAT_match_eval();
    }
}
