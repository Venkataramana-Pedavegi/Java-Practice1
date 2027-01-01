import java.util.Scanner;

public class Area1 {
    void area(){
        System.out.println("area");
    }
    
}
class Rectangle extends Area{
    void area(int l, int b){
    System.out.println("Area is:"+(l*b));
    }
}
class Circle extends Area{
    void area(float r){

        System.out.println("Arae is:"+(r*3.14*r));
    }
}
class Square extends Area{
    void area(double d){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter d value");
        d=sc.nextDouble();
        System.out.println("area is:"+(d*d));
    }

}
class main11{
    public static void main(String[] args) {
        Square s1=new Square();
        Circle c1=new Circle();
        Rectangle r1=new Rectangle();
        s1.area();
        c1.area();
        r1.area();
    }
}


    

