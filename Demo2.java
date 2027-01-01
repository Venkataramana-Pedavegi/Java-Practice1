class Animal{
    void add(float a,float b){
    System.out.println("sum:"+(a+b));
    }
    void add(int a,int b){
        System.out.println("sum:"+(a+b));
    }
}

public class Demo2 {
    public static void main(String[] args) {
        Animal a1=new Animal();
        a1.add(4.5f,7.4f);
        a1.add(4,6);
    }
}
