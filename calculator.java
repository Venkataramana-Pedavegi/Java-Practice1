class calc{
    public int add(int n1,int n2,int n3){
        return n1+n2+n3;
    }
    public double add(int n1, double n2){
        return n1+n2;
    }
    public int add(int n1, int n2 ){
        return n1+n2;
    }
}


public class calculator {
    public static void main(String a[]){
        calc c1=new calc();
        int r1=c1.add(2,3,4);
        System.out.println(r1);
        int r2=c1.add(24, 45);
        System.out.println(r2);
        double r3=c1.add(4,2.3);
        System.out.println(r3);
    }
    
}
