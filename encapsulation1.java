class student{
   private int age;
    private String name;

    public int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }
    public void setAge(int a){
        age = a;
    }
    public void setName(String n){
        name = n;
    }

}
public class encapsulation1 {
    public static void main(String args[]){
        student s1=new student();
        s1.setName("chinni");
        s1.setAge(18);
        System.out.println(s1.getName()+ " : "+s1.getAge());

    }
    
}
