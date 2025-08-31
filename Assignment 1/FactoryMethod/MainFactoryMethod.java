package FactoryMethod;
public class MainFactoryMethod {
    public static void main(String[] args) {
        // Example usage:
        ExamFactory factory = new JeeMCQEvaluatorFactory();
        ExamEvaluator evaluator = factory.createEvaluator();
        evaluator.evaluate("Sample response for JEE MCQ");

        factory = new GateEssayEvaluatorFactory();
        evaluator = factory.createEvaluator();
        evaluator.evaluate("Sample response for GATE Essay");

        factory = new JeeTrueFalseEvaluatorFactory();
        evaluator = factory.createEvaluator();
        evaluator.evaluate("Sample response for JEE True/False");

        factory = new GateMCQEvaluatorFactory();
        evaluator = factory.createEvaluator();
        evaluator.evaluate("Sample response for GATE MCQ");

        factory = new JeeFillinEvaluatorFactory();
        evaluator = factory.createEvaluator();
        evaluator.evaluate("Sample response for JEE Fill-in-the-blank");

        factory = new GateFillinEvaluatorFactory();
        evaluator = factory.createEvaluator();
        evaluator.evaluate("Sample response for GATE Fill-in-the-blank");

        factory = new JeeEssayEvaluatorFactory();
        evaluator = factory.createEvaluator();
        evaluator.evaluate("Sample response for JEE Essay");

        factory = new GateTrueFalseEvaluatorFactory();
        evaluator = factory.createEvaluator();
        evaluator.evaluate("Sample response for GATE True/False");

        factory = new bitsatMCQEvaluatorFactory();
        evaluator = factory.createEvaluator();
        evaluator.evaluate("Sample response for BITSAT MCQ");   

        factory = new bitsatTrueFalseEvaluatorFactory();
        evaluator = factory.createEvaluator();
        evaluator.evaluate("Sample response for BITSAT True/False");

        factory = new bitsatFillinEvaluatorFactory();
        evaluator = factory.createEvaluator();
        evaluator.evaluate("Sample response for BITSAT Fill-in-the-blank");

        factory = new bitsatEssayEvaluatorFactory();
        evaluator = factory.createEvaluator();
        evaluator.evaluate("Sample response for BITSAT Essay");

        factory = new JeematchEvaluatorFactory();
        evaluator = factory.createEvaluator();
        evaluator.evaluate("Sample response for JEE Match the following");

        factory = new bitsatmatchEvaluatorFactory();
        evaluator = factory.createEvaluator();
        evaluator.evaluate("Sample response for BITSAT Match the following");

        factory = new GatematchEvaluatorFactory();
        evaluator = factory.createEvaluator();
        evaluator.evaluate("Sample response for GATE Match the following");
    }
}
