class student{
    int age;
    String name;
    public int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setName(String name){
        this.name = name;
    }
}
public class this1 {
    public static void main(String args[]){
        student s1=new student();
        s1.setAge(20);
        s1.setName("ramana");
        System.out.println(s1.getName()+ " : "+ s1.getAge());

    }
    
}
