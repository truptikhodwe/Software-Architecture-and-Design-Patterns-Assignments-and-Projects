package FactoryMethod;
import FactoryMethod.gateLib.GATE_truefalse_eval;
public class bitsatTrueFalseEvaluatorFactory extends ExamFactory{
    public ExamEvaluator createEvaluator(){
        return new GATE_truefalse_eval();
    }
}