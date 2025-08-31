package AbstractFactory;

public class BITSATExamFactory extends ExamFactory {
    public ExamEvaluator createMcqEvaluator() {
        return new AbstractFactory.bitsatlib.BITSAT_mcq_eval();
    }
    public ExamEvaluator createFillInEvaluator() {
        return new AbstractFactory.bitsatlib.BITSAT_fillin_eval();
    }
    public ExamEvaluator createEssayEvaluator() {
        return new AbstractFactory.bitsatlib.BITSAT_essay_eval();
    }
    public ExamEvaluator createTrueFalseEvaluator() {
        return new AbstractFactory.bitsatlib.BITSAT_truefalse_eval();
    }
    public ExamEvaluator createMatchEvaluator() {
        return new AbstractFactory.bitsatlib.BITSAT_match_eval();
    }
}
