package FactoryMethod;

import FactoryMethod.gateLib.GATE_fillin_eval;

public class GateFillinEvaluatorFactory extends ExamFactory{
    public ExamEvaluator createEvaluator(){
        return new GATE_fillin_eval();
    }
}