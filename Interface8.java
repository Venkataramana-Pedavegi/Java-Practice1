interface Person{
    void displayDetails();
}
abstract class Student implements Person{
    String name,id;
    Student(String name,String id ){
        this.name = name;
        this.id=id;
    }
     public void displayDetails(){
        System.out.println("Student name:"+name);
        System.out.println("Student id:"+id);
    }
}
class details extends Student{
    details(String name,String id ){
        super(name, id);
    }
    //public void displayDetails(){
     //   System.out.println("Student name:"+name);
       // System.out.println("Student id:"+id);
    //}
}
public class Interface8 {
    public static void main(String[] args) {
        Student s1=new details("Ramana","64r");
            s1.displayDetails();
        
    }
}
