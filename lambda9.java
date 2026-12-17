
import java.util.*;
import java.util.function.BiFunction;

public class lambda9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BiFunction<Integer, Integer, Integer> add =
            (a, b) -> a + b;

        BiFunction<Integer, Integer, Integer> sub =
            (a, b) -> a - b;

        BiFunction<Integer, Integer, Integer> mul =
            (a, b) -> a * b;

        BiFunction<Integer, Integer, Integer> div =
            (a, b) -> a / b;

        BiFunction<Integer, Integer, Integer> rem =
            (a, b) -> a % b;

        int choice;

        do {
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Remainder");
            System.out.println("6. Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 5) {

                System.out.println("Enter two numbers:");
                int a = sc.nextInt();
                int b = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.println(add.apply(a, b));
                        break;

                    case 2:
                        System.out.println(sub.apply(a, b));
                        break;

                    case 3:
                        System.out.println(mul.apply(a, b));
                        break;

                    case 4:
                        if (b != 0)
                            System.out.println(div.apply(a, b));
                        else
                            System.out.println("Division by zero not allowed");
                        break;

                    case 5:
                        if (b != 0)
                            System.out.println(rem.apply(a, b));
                        else
                            System.out.println("Division by zero not allowed");
                        break;
                }
            }
            else if (choice != 6) {
                System.out.println("Invalid choice");
            }

        } while (choice != 6);

        System.out.println("Calculator terminated");

        sc.close();
    }
}
