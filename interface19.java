interface largest{
    void display();
}
abstract class Parent implements largest{
   double a;
   double b;
   double c;
   Parent(double a, double b, double c ){
    this.a=a;
    this.b=b;
    this.c=c;
    System.out.println("largest of three numbers");
   }
   public void display(){
    if(a>b){
        System.out.println("a is largest");
    }
    else if(b>c){
        System.out.println("b is largest");
    }
    else{
        System.out.println("c is largest");
    }
    }
}
class child extends Parent{
    child(double a, double b, double c){
        super(a, b, c);
    }
}
public class interface19 {
    public static void main(String[] args) {
       Parent p1=new child(27,56,34);
       p1.display();
    }
    
}
