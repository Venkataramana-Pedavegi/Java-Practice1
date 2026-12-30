interface A{
    void show();
}
interface B{
    void print();
}
class D implements A , B{
     public void show(){
        System.out.println("interface A");
    }
     public void print(){
        System.out.println("interface B");
    }

}
public class interface1 {
    public static void main(String[] args) {
      D c1=new D();
      c1.show();
      c1.print();
    }
    
}
