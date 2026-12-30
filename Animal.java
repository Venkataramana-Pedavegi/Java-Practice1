public class Animal {
    void eat(){
        System.out.println("eating");
    }
    
}
class wild extends Animal{
    void kill(){
        System.out.println("killing");
    }
}
class Lion extends wild{
    void rule(){
        System.out.println("rulling");
    }
}
class animal1{
    public static void main(String[] args) {
        Lion l1=new Lion();
        l1.eat();
        l1.kill();
        l1.rule();
    }
}
