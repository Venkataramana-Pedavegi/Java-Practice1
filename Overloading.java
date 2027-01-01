class Add{
    int add(int a,int b){
       return a+b;
    }
    float add(float a,float b,float c){
        return a+b+c;
        }
}
public class Overloading {
    public static void main(String[] args) {
        Add a1=new Add();
        int result1=a1.add(4,6);
        float result2=a1.add(5.7f,8.4f,3.7f);
        System.out.println(+result1);
        System.out.println(+result2);
    }
}
