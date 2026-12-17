
    
import java.util.function.BiFunction;

public class lambda8 {

    public static void main(String[] args) {

        BiFunction<Integer, Integer, Integer> rem =
            (a, b) -> a % b;

        System.out.println(rem.apply(20, 6));
    }
}


