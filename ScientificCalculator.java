public class ScientificCalculator {

    static class Calculator {

        // Method Overloading
        int add(int a, int b) {
            return a + b;
        }

        double add(double a, double b) {
            return a + b;
        }

        int subtract(int a, int b) {
            return a - b;
        }

        double subtract(double a, double b) {
            return a - b;
        }

        int multiply(int a, int b) {
            return a * b;
        }

        double multiply(double a, double b) {
            return a * b;
        }

        // Exception Handling
        double divide(int a, int b) {
            try {
                if (b == 0) {
                    throw new ArithmeticException();
                }
                return (double) a / b;
            } catch (ArithmeticException e) {
                System.out.println("Error: Cannot divide by zero");
                return 0;
            }
        }

        // Data Science Function
        double mean(double a, double b, double c) {
            return (a + b + c) / 3;
        }

        // Simple AI Score
        double aiScore(double feature1, double feature2, double feature3) {
            return (feature1 + feature2 + feature3) / 3;
        }
    }

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        System.out.println("===== AI & DATA SCIENCE CALCULATOR =====");

        System.out.println("\nAddition");
        System.out.println(calc.add(10, 20));
        System.out.println(calc.add(5.5, 2.5));

        System.out.println("\nSubtraction");
        System.out.println(calc.subtract(20, 5));
        System.out.println(calc.subtract(10.5, 3.2));

        System.out.println("\nMultiplication");
        System.out.println(calc.multiply(5, 4));
        System.out.println(calc.multiply(2.5, 4.0));

        System.out.println("\nDivision");
        System.out.println(calc.divide(20, 4));
        calc.divide(10, 0);

        System.out.println("\nData Science - Mean");
        System.out.println("Mean = " +
                calc.mean(80, 70, 90));

        System.out.println("\nAI Score Prediction");
        System.out.println("AI Score = " +
                calc.aiScore(85, 75, 95));
    }
}
