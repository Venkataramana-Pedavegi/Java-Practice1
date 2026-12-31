interface Printable{
    void display();
}
interface Showable{
    void show();
}
abstract class Display implements Printable,Showable{
    public void display(){
        System.out.println("Printable");
    }
     public void show(){
        System.out.println("Showable");
    }
}
class child1 extends Display{
      void child(){
       super.display();
       super.show();
        System.out.println("child class");
    }
}
public class Interface13 {
    public static void main(String[] args) {
        Display d1=new child1();
        d1.show();
        d1.display();
    }
}
