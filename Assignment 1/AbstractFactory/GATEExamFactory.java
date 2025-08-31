package AbstractFactory;

public class GATEExamFactory extends ExamFactory {
    public ExamEvaluator createMcqEvaluator() {
        return new AbstractFactory.gateLib.GATE_mcq_eval();
    }

    public ExamEvaluator createFillInEvaluator() {
        return new AbstractFactory.gateLib.GATE_fillin_eval();
    }

    public ExamEvaluator createEssayEvaluator() {
        return new AbstractFactory.gateLib.GATE_essay_eval();
    }

    public ExamEvaluator createTrueFalseEvaluator() {
        return new AbstractFactory.gateLib.GATE_truefalse_eval();
    }

    public ExamEvaluator createMatchEvaluator() {
        return new AbstractFactory.gateLib.GATE_match_eval();
    }
}
