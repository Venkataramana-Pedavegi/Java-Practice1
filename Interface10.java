interface Shape{
    void area();
}
abstract class Circle implements Shape{
    double radius;
    Circle(double radius){
        this.radius=radius;
        System.out.println("radius of the circle");
    }
    public void area(){
        System.out.println(3.14*radius*radius);
    }
}
class circle1 extends Circle{
    public circle1(double radius){
        super(radius);
    }
}
public class Interface10 {
    public static void main(String[] args) {
        Circle c1=new circle1(57.5);
        c1.area();

    }
    
}
