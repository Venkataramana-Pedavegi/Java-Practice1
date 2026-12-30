interface A{
    void display();
}
interface B{
    void print();

}
class C implements A , B{
    public void display(){
        System.out.println("class a");
    }
    public void print(){
        System.out.println("class B");
    }
}
class D implements A,B{
    public void display(){
        System.out.println("class a");
    }
    public void print(){
        System.out.println("class B");
    }
}
public class Interface2 {
    public static void main(String[] args) {
        C c1=new C();
        D d1=new D();
        c1.display();
        c1.print();
        d1.display();
        d1.print();

    }
    
}
