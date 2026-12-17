class A{
    public void show(){
        System.out.println("in A show");
    }
    public void config(){
        System.out.println("in config");
    }
}
class B extends A{
    public void show(){
        System.out.println("second int");
    }
}
public class overriding {
    public static void main(String[] args) {
        B ob = new B();
        ob.show();
        ob.config();
    }
    
}
