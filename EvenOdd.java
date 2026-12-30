

import java.util.*;

public class EvenOdd {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        System.out.println("Even numbers:");
        numbers.stream()
               .filter(n -> n % 2 == 0)
               .forEach(n -> System.out.println(n));

        System.out.println("Odd numbers:");
        numbers.stream()
               .filter(n -> n % 2 != 0)
               .forEach(n -> System.out.println(n));
    }
}

    

