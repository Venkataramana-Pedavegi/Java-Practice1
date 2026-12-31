interface Animal{
    void eating();
}
abstract class LivingBeing implements Animal{
    public void eating(){
        System.out.println("LivingBeing");
    }

}
class Dog extends LivingBeing{
    public void eating(){
         super.eating();
         System.out.println("eating");
    }
}
public class Interface12 {
    public static void main(String[] args) {
        LivingBeing l1=new Dog();
        l1.eating();

    }
}
