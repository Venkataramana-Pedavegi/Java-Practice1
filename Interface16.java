interface Shape{
    void area();
}
interface Color{
    void getColor();
}
abstract class Circle implements Shape,Color{
    public void area(){
        System.out.println("method area");
    }
    public void getColor(){
        System.out.println("method getColor");
    }
}
class child extends Circle{
    void display(){
        area();
        getColor();
        System.out.println("child class method");
    }
}
public class Interface16 {
    public static void main(String[] args) {
        Circle c1=new child();
        child C1=new child();
        c1.area();
        c1.getColor();
        C1.display();

    }
}
