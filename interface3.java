interface Animal{
    void sound();
}
class Dog implements Animal{
    public void sound(){
    System.out.println("bow bow");
}
}
class Cat implements Animal{
     public void sound(){
    System.out.println("meow meow");
}
}
public class interface3 {
    public static void main(String[] args) {
        Dog d1=new Dog();
        Cat c1=new Cat();
        d1.sound();
        c1.sound();
    }
    
}
