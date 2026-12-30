import java.util.Arrays;
import java.util.List;
import java.util.function.ToDoubleFunction;

public class Average1 {
     public static void main(String[] args) {

        List<Double> numbers = Arrays.asList(10.5, 20.5, 30.5, 40.5, 50.5);

        ToDoubleFunction<Double> value = n -> n;

        double average = numbers.stream()
                                .mapToDouble(value)
                                .average()
                                .orElse(0.0);

        System.out.println("Average of numbers: " + average);
    }
    
}
