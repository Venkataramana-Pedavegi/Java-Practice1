import java.util.Scanner;

public class Addition { 
    int res;
    void read(){
        int n1;
        int n2;
        Scanner sc =new Scanner(System.in);
        System.out.println("enter first number");
        n1=sc.nextInt();
        System.out.println("enter second number");
        n2=sc.nextInt();
        res=n1+n2;

    }
    void display(){
        System.out.println("Addition:"+res);
    }
    
}
class subtraction{
    int res;
    void read(){
        int n1;
        int n2;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number");
        n1=sc.nextInt();
        System.out.println("enter second number");
        n2=sc.nextInt();
        res=n1-n2;
    }
    void display(){
         System.out.println("Subtraction:"+res);
    }
}
class multiplication{
    int res;
    void read(){
        int n1;
        int n2;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first number");
        n1=sc.nextInt();
        System.out.println("enter second number");
        n2=sc.nextInt();  
        res = n1*n2;  
    }
    void display(){
        System.out.println("multiplication:"+res);
    }
}
class division{
    int res;
    void read(){
        int n1;
        int n2;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first number");
        n1=sc.nextInt();
        System.out.println("enter second number");
        n2=sc.nextInt();  
        res = n1/n2;   
    }
    void display(){
         System.out.println("division:"+res);
 
    }
}
class modulo{
    int res;
    void read(){
        int n1;
        int n2;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first number");
        n1=sc.nextInt();
        System.out.println("enter second number");
        n2=sc.nextInt();  
        res = n1%n2;
    }
    void display(){
        System.out.println("modulo division:"+res);
    }
}
class calculator{
    public static void main(String[] args) {
        
        Addition a1=new Addition();
        a1.read();
        a1.display();
        subtraction s1=new subtraction();
        s1.read();
        s1.display();
        multiplication m1=new multiplication();
        m1.read();
        m1.display();
        division d1=new division();
        d1.read();
        d1.display();
        modulo m2=new modulo();
        m2.read();
        m2.display();
    }
}
