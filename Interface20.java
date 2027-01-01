interface Prime{
    void number();
}
abstract class Parent implements Prime{
    int n;
    int count;
    Parent(int n){
        System.out.println("parent class");
    }
    public void number(){
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                count++;
            }
        }

        if (count == 2) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not a Prime Number");
        }
    }
}
class child extends Parent{
    child(int n){
        super(n);
    }
}

public class Interface20 {
    public static void main(String[] args) {
        Parent p1=new child(76);
        p1.number();
    }
}
