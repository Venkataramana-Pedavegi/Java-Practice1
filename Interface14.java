interface Vehicle{
    void display();
}
abstract class Engine implements Vehicle{
    public void display(){
        System.out.println("Vehicle ");
    }
}
class Car extends Engine{
     void Car1(){
         display();
        System.out.println("Car has a engine");
    }
}
public class Interface14 {
    public static void main(String[] args) {
        Engine e1=new Car();
        Car c1=new Car();
        e1.display();
        c1.Car1();
    }
}
