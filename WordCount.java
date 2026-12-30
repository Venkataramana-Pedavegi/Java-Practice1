import java.util.Scanner;
import java.util.function.Function;

public class WordCount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine();

        Function<String, Integer> count = str -> {
            if (str.trim().isEmpty()) {
                return 0;
            }
            return str.trim().split("\\s+").length;
        };

        int result = count.apply(sentence);

        System.out.println("Number of words: " + result);

        sc.close();
    }
    
}
