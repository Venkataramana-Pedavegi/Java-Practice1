import java.util.Scanner;

public class student1 {
    String name, id;
    static String collegeName="SVEC";

    void read(){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your name");
        name = sc.next();
        System.out.println("enter your id");
        id=sc.next();
    }
    void display(){
        System.out.println("name:"+name);
        System.out.println("id:"+id);
        System.out.println("collegeName:"+collegeName);
    }
}
    class studentDemo{
        public static void main(String[] args) {
            student1 s1=new student1();
            s1.read();
            s1.display();

            student1 s2=new student1();
            s2.read();
            s2.display();

        }
        
    }



    

