package FactoryMethod;
import FactoryMethod.gateLib.GATE_match_eval;
public class GatematchEvaluatorFactory extends ExamFactory{
    public ExamEvaluator createEvaluator(){
        return new GATE_match_eval();
    }
}
