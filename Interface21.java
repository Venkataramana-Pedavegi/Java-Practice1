
interface Factorial {
    void display();
}

abstract class Parent implements Factorial {
    int n;
    int fact = 1;

    Parent(int n) {
        this.n = n;
        System.out.println("Calculate factorial");
    }

    public void display() {
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        System.out.println("Factorial: " + fact);
    }
}

class Child extends Parent {
    Child(int n) {
        super(n);
    }
}

public class Interface21 {
    public static void main(String[] args) {
        Parent p1 = new Child(5);
        p1.display();
    }
}
