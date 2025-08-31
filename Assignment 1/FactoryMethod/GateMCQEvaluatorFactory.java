package FactoryMethod;
import FactoryMethod.gateLib.GATE_mcq_eval;
public class GateMCQEvaluatorFactory extends ExamFactory{
    public ExamEvaluator createEvaluator(){
        return new GATE_mcq_eval();
    }
}