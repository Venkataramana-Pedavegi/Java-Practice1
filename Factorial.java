import java.util.Scanner;
import java.util.function.IntFunction;

public class Factorial {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        IntFunction<Integer> factorial = num -> {
            int fact = 1;

            for (int i = 1; i <= num; i++) {
                fact = fact * i;
            }

            return fact;
        };

        System.out.println("Factorial: " + factorial.apply(n));

        sc.close();
    }
    
}
