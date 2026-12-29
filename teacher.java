import java.util.*;
 class student{
    String SName,Sid;
    static String collegeName="SVEC";   

    void read(String SName, String Sid){   
        this.SName=SName;
        this.Sid=Sid;
    }
    void display(){
        System.out.println("SName:"+SName);
        System.out.println("Sid:"+Sid);
        System.out.println("collegeName:"+collegeName);
    }

}
public class teacher {
    String name,id;
    int rating;
    static String workingArea="SVEC";

    void read(){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your name");
        name=sc.next();
        System.out.println("enter your id");
        id=sc.next();
        System.out.println("rating");
        rating = sc.nextInt();
        //sc.close();
    }
    void display(){
        System.out.println("name:"+name);
        System.out.println("id:"+id);
        System.out.println("rating:"+rating);
        System.out.println("workingArea:"+workingArea);
    }
    void studentDetails(){
        Scanner sc=new Scanner(System.in);
        student s1=new student();
        System.out.println("Enter student name");
        String SName=sc.next();
        System.out.println("enter your id");
        String Sid=sc.next();
        System.out.println("Sname:"+SName);
        System.out.println("Sid:"+Sid);
        s1.read(SName, Sid);
        s1.display();
        //sc.close();

    }
    
}
class teacherDemo{
    public static void main(String[] args) {
        teacher t1=new teacher();
        t1.read();
        t1.display();
        t1.studentDetails();

        teacher t2=new teacher();
        t2.read();
        t2.display();
        t2.studentDetails();
    }
}
