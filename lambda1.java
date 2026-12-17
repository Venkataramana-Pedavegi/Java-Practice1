public class lambda1 {


    interface Add {
        int calculate(int a, int b);
    }

    public static void main(String[] args) {

        Add sum = (a, b) -> a + b;

        int result = sum.calculate(10, 20);

        System.out.println("Sum = " + result);
    }
}

    

