import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CalculatorTest {

    public static void main(String[] args) throws Exception {

        Method calculate = Calculator.class.getDeclaredMethod(
                "Calculate", List.class, List.class);

        calculate.setAccessible(true);

        List<Float> numbers = new ArrayList<>(
                Arrays.asList(2f, 3f, 4f));

        List<String> operations = new ArrayList<>(
                Arrays.asList("+", "*"));

        calculate.invoke(null, numbers, operations);

        float expected = 14.0f;
        float actual = Calculator.finalResult;

        if (Math.abs(expected - actual) < 0.0001f) {
            System.out.println("UNIT TEST PASSED");
        } else {
            throw new AssertionError(
                    "Expected: " + expected + ", Actual: " + actual);
        }

        System.out.println("Expected: " + expected);
        System.out.println("Actual: " + actual);
    }
}