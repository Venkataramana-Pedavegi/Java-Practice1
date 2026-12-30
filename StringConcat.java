import java.util.Scanner;
import java.util.function.BiFunction;

public class StringConcat {
     public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first string:");
        String s1 = sc.nextLine();

        System.out.println("Enter second string:");
        String s2 = sc.nextLine();

        BiFunction<String, String, String> concat = (a, b) -> a + b;

        String result = concat.apply(s1, s2);

        System.out.println("Concatenated String: " + result);

        sc.close();
    }
    
}
