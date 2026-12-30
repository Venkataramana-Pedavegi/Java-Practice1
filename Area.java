//import java.util.*;
public class Area {
    double result;
}
class Rectangle extends Area{
    Rectangle(int l,int b){
          result=(l*b);
    }
    void display(){
        System.out.println("Area is:"+result);
    }
}
class Circle extends Area{
    Circle(float r){
        result=(3.14*r*r);
    }
    void display(){
        System.out.println("Area is:"+result);
    }
}
class Square extends Area{
    Square(double d ){
        result=(d*d);
    }
    void display(){
        System.out.println("Area is:"+result);
    }
}
class Demo{
    public static void main(String[] args) {
        Rectangle r1=new Rectangle(4, 7);
        Square s1=new Square(4.7);
        Circle c1=new Circle(4f);
        r1.display();
        s1.display();
        c1.display();

    }
}