interface Vehicle{
    void start();
    void stop();
}
abstract class Vehicles implements Vehicle{
    public void start(){
        System.out.println("Start the vehicle");
    }
    public void stop(){
        System.out.println("stop the vehicle");
    }
    public void Car(){
        System.out.println("Vehicle type is car");
    }
    public void Bike(){
        System.out.println("vehicle type is Bike");
    }

}
class VehicleType extends Vehicles{
    
    //void Car();
    public void Car(){
        start();
        stop();
        System.out.println("Vehicle type is car");
    }
    public void Bike(){
         start();
        stop();
        System.out.println("vehicle type is Bike");
    }

    }

public class Interface6 {
    public static void main(String[] args) {
        Vehicles v1=new VehicleType();
        //v1.start();
        //v1.stop();
        v1.Car();
        v1.Bike();
    }
    
}
