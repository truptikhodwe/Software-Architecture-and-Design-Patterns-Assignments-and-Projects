package AbstractFactory;

public class JEEExamFactory extends ExamFactory {
    public ExamEvaluator createMcqEvaluator() {
        return new AbstractFactory.jeeLib.JEE_mcq_eval();
    }

    public ExamEvaluator createFillInEvaluator() {
        return new AbstractFactory.jeeLib.JEE_fillin_eval();
    }

    public ExamEvaluator createEssayEvaluator() {
        return new AbstractFactory.jeeLib.JEE_essay_eval();
    }

    public ExamEvaluator createTrueFalseEvaluator() {
        return new AbstractFactory.jeeLib.JEE_truefalse_eval();
    }

    public ExamEvaluator createMatchEvaluator() {
        return new AbstractFactory.jeeLib.JEE_match_eval();
    }
}
