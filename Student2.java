interface Student{
    void getName(String Name);
    void getMarks(double marks);
}
abstract class StudentDetails implements Student{
    public void getName(String Name){
        System.out.println("Student name:"+Name);
    }
    public void getMarks(double marks){
        System.out.println("Student name:"+marks);
    }
}
class students extends StudentDetails{
    void details(String Name){
        getName(Name);
    }
    void details(double marks){
        getMarks(marks);
    }
}
public class Student2 {
    public static void main(String[] args) {
        StudentDetails s1=new students();
        s1.getName("ramana");
        s1.getMarks(94.6);
    }
    
}
