package FactoryMethod;
import FactoryMethod.gateLib.GATE_mcq_eval;
public class bitsatMCQEvaluatorFactory extends ExamFactory{
    public ExamEvaluator createEvaluator(){
        return new GATE_mcq_eval();
    }
}