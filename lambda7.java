    import java.util.function.BiFunction;

public class lambda7 {

    public static void main(String[] args) {

        BiFunction<Integer, Integer, Integer> div =
            (a, b) -> a / b;

        System.out.println(div.apply(20, 5));
    }
}
    

