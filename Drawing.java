
interface Types {
    void type1();
}

interface Types1 {
    void type2();
}

abstract class Shapes implements Types {

    public void type1() {
        System.out.println("Type 1 method");
    }

    public void print1() {
        System.out.println("Types");
    }

    public void print2() {
        System.out.println("Types");
    }

    abstract void draw();
}

class Rectangle extends Shapes {

    //@Override
    //public void print1() {
   //     System.out.println("Rectangle print1");
    //}

    //@Override
    //public void print2() {
    //    System.out.println("Rectangle print2");
    //}

    //@Override
    void draw() {
        print1();
        print2();
        System.out.println("Drawing Rectangle");
    }
}

class Circle extends Shapes {

    @Override
    void draw() {
        print1();
        print2();
        System.out.println("Drawing Circle");
    }
}

public class Drawing {

    public static void main(String[] args) {

        Shapes s1 = new Rectangle();
        Shapes c1 = new Circle();

        System.out.println("Rectangle:");
        s1.draw();

        System.out.println("\nCircle:");
        c1.draw();
    }
}
