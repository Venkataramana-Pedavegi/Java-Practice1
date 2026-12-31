interface Calculator{
    void add(double n1, double n2);
    void subtract(double n1, double n2);
}
abstract class MyCalculator implements Calculator{
    public void add(double n1, double n2){
        System.out.println("addition:"+(n1+n2));
    }
    public void subtract(double n1, double n2){
        System.out.println("addition:"+(n1-n2));
    }

}
class Addition extends MyCalculator{
    void addition(double n1, double n2){
            add(n1, n2);
            subtract(n1, n2);
    }

}
public class Cal {
    public static void main(String[] args) {
        MyCalculator c1=new Addition();
        c1.add(9.6,7.8);
        c1.subtract(8.9,3.2);
     }
    
}
