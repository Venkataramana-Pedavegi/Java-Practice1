import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;

public class MaxMin {
     public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 25, 5, 40, 15, 2, 50);

        BinaryOperator<Integer> max = (a, b) -> a > b ? a : b;
        BinaryOperator<Integer> min = (a, b) -> a < b ? a : b;

        int maximum = numbers.stream().reduce(max).orElse(0);
        int minimum = numbers.stream().reduce(min).orElse(0);

        System.out.println("Maximum value: " + maximum);
        System.out.println("Minimum value: " + minimum);
    }
    
}
