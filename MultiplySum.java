import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;

public class MultiplySum {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        BinaryOperator<Integer> sum = (a, b) -> a + b;
        BinaryOperator<Integer> multiply = (a, b) -> a * b;

        int totalSum = numbers.stream().reduce(sum).orElse(0);
        int totalMultiply = numbers.stream().reduce(multiply).orElse(1);

        System.out.println("Sum of elements: " + totalSum);
        System.out.println("Multiplication of elements: " + totalMultiply);
    }
    
}
