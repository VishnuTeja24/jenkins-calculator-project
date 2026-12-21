public class CalculatorTest {

    public static void main(String[] args) {

        if (Calculator.add(10, 5) != 15) {
            throw new AssertionError("Addition Test Failed");
        }

        if (Calculator.subtract(10, 5) != 5) {
            throw new AssertionError("Subtraction Test Failed");
        }

        if (Calculator.multiply(10, 5) != 50) {
            throw new AssertionError("Multiplication Test Failed");
        }

        System.out.println("All Tests Passed!");
    }
}
