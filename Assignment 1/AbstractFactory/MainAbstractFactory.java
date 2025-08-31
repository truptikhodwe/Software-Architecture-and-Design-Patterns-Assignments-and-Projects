package AbstractFactory;

public class MainAbstractFactory {
    public static void main(String[] args) {
        ExamFactory gateFactory = new GATEExamFactory();
        ExamFactory jeeFactory = new JEEExamFactory();
        ExamFactory BitsatFactory = new BITSATExamFactory();

        String[] responses = {"Answer1", "Answer2", "Answer3", "Answer4", "Answer5"};

        gateFactory.createMcqEvaluator().evaluate(responses[0]);
        gateFactory.createFillInEvaluator().evaluate(responses[1]);
        gateFactory.createEssayEvaluator().evaluate(responses[2]);
        gateFactory.createTrueFalseEvaluator().evaluate(responses[3]);
        gateFactory.createMatchEvaluator().evaluate(responses[4]);

        jeeFactory.createMcqEvaluator().evaluate(responses[0]);
        jeeFactory.createFillInEvaluator().evaluate(responses[1]);
        jeeFactory.createEssayEvaluator().evaluate(responses[2]);
        jeeFactory.createTrueFalseEvaluator().evaluate(responses[3]);
        jeeFactory.createMatchEvaluator().evaluate(responses[4]);

        BitsatFactory.createMcqEvaluator().evaluate(responses[0]);
        BitsatFactory.createFillInEvaluator().evaluate(responses[1]);
        BitsatFactory.createEssayEvaluator().evaluate(responses[2]);
        BitsatFactory.createTrueFalseEvaluator().evaluate(responses[3]);
        BitsatFactory.createMatchEvaluator().evaluate(responses[4]);
    }
}
