import java.util.Scanner;

public class Employee {
    String id,name;
    float salary;
    void read(){
       
        Scanner sc= new Scanner(System.in);
        System.out.println("enter tour id");
        id=sc.next();
         System.out.println("enter your name");
        name=sc.next();
         System.out.println("enter your salary");
        salary=sc.nextFloat();
}
void display(){
    System.out.println("name:"+name);
    System.out.println("id:"+id);
    System.out.println("salary:"+salary);
    
}
}
 class programmer extends Employee{
    float bonus=10000.0f;
    void print(){
        System.out.println("bonus:"+bonus);
    }
 }
 class EmployeeDemo {
    public static void main(String[] args) {
        programmer p1=new programmer();

        p1.read();
        p1.display();
        p1.print();

    }
}
