import java.util.*;
public class Addition1 {
    int res;
    void perform(int n1,int n2){
        res=n1+n2;
    }
    void display(){
        System.out.println("Addition:"+res);
    }
         
}
class subtraction1{
    int res;
    void perform(int n1,int n2){
        res=n1-n2;
    }
    void display(){
        System.out.println("subtraction:"+res);
    }

}
class mul{
    int res;
    void perform(int n1,int n2){
        res=n1*n2;
    }
    void display(){
        System.out.println("mul:"+res);
    }

}
class div{
    int res;
    void perform(int n1,int n2){
        res=n1/n2;
    }
    void display(){
        System.out.println("div:"+res);
    }

}
class mod{
    int res;
    void perform(int n1,int n2){
        res=n1%n2;
    }
    void display(){
        System.out.println("mod:"+res);
    }
    
}
class cal{
    public static void main(String[] args) {
        int n1;
        int n2;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number");
        n1=sc.nextInt();
        System.out.println("enter second number");
        n2=sc.nextInt();
       
         
            System.out.println("enter your option (1-5):");
            int op =sc.nextInt();

            System.out.println("enter number for reputation");
            int n=sc.nextInt();

            switch (op) {
                case 1:
                    Addition1 a1=new Addition1();
                    for(int i=0;i<n;i++){
                    a1.perform(n1, n2);
                     a1.display();
                    }
                    break;
                case 2:
                    subtraction1 s1=new subtraction1();
                    for(int i=0;i<n;i++){
                    s1.perform(n1, n2);
                     s1.display();
                    }
                    break;
                case 3:
                    mul m1=new mul();
                    for(int i=0;i<n;i++){
                    m1.perform(n1, n2);
                     m1.display();
                    }
                    break;
                case 4:
                    div d1=new div();
                    for(int i=0;i<n;i++){
                    d1.perform(n1, n2);
                     d1.display();
                    }
                    break;
                case 5:
                    mod o1=new mod();
                    for(int i=0;i<n;i++){
                    o1.perform(n1, n2);
                     o1.display();
                    }
                    break;
            
                default:
                    System.out.println("please enter valid operation");
                    break;
            }
            sc.close();
         }
         //sc.close();

    }

