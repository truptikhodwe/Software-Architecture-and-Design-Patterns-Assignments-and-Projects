package FactoryMethod;

import FactoryMethod.gateLib.GATE_fillin_eval;

public class bitsatFillinEvaluatorFactory extends ExamFactory{
    public ExamEvaluator createEvaluator(){
        return new GATE_fillin_eval();
    }
}