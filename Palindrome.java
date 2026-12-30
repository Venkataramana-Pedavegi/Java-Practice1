
import java.util.Scanner;
import java.util.function.Predicate;

public class Palindrome {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = sc.nextLine();

        Predicate<String> isPalindrome = s -> {
            String rev = new StringBuilder(s).reverse().toString();
            return s.equalsIgnoreCase(rev);
        };

        if (isPalindrome.test(str)) {
            System.out.println(str + " is a Palindrome");
        } else {
            System.out.println(str + " is Not a Palindrome");
        }

        sc.close();
    }
}
