package FactoryMethod;
import FactoryMethod.gateLib.GATE_essay_eval;

public class bitsatEssayEvaluatorFactory extends ExamFactory{
    public ExamEvaluator createEvaluator(){
        return new GATE_essay_eval();
    }
}