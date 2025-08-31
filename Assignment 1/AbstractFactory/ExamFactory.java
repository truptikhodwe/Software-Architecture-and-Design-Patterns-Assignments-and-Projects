package AbstractFactory;

public abstract class ExamFactory {
    public abstract ExamEvaluator createMcqEvaluator();
    public abstract ExamEvaluator createFillInEvaluator();
    public abstract ExamEvaluator createEssayEvaluator();
    public abstract ExamEvaluator createTrueFalseEvaluator();
    public abstract ExamEvaluator createMatchEvaluator();
}
