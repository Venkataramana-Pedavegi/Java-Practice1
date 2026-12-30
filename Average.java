import java.util.Arrays;
import java.util.List;

public class Average {
    public static void main(String[] args) {

        List<Double> numbers = Arrays.asList(10.5, 20.5, 30.5, 40.5, 50.5);

        double average = numbers.stream()
                                .mapToDouble(n -> n)
                                .average()
                                .orElse(0.0);

        System.out.println("Average: " + average);
    }
    
}
