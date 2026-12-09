class student{
    int age;
    String name;
    public student(){
        age=20;
        name="chinni";
    }
    public student(int a,String n){
        age =a;
        name = n;
    }

    public int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }
    public void setAge(int a){
        age=a;
    }
    public void setName(String n){
        name=n;
    }
}

public class constructor1 {
    public static void main(String args[]){
        student s1=new student();
        student s2=new student(18,"chinni");

        //s1.setAge(20);
        //s1.setName("sai");
        System.out.println(s1.getName()+ " : "+s1.getAge());
         System.out.println(s2.getName()+ " : "+s2.getAge());





    }
    
}
