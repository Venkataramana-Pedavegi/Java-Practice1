interface Number{
    void EvenOdd();
}
abstract class Number1 implements Number{
    int n;
    Number1(int n){
        this.n=n;
    }
    public void EvenOdd(){
    if(n%2==0){
        System.out.println("even number");
    }   
    else{
        System.out.println("odd number");
    }
}
}
class child extends Number1{
             child(int n){
                super(n);
             
    }
}
public class Interface18 {
    public static void main(String[] args) {
        Number1 n1=new child(25);
        n1.EvenOdd();
    }
    
}
