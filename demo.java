class calculator{
    //int n1=10;
    //int n2=20;
    public  int add(int n1,int n2){
        int result  = n1+n2;
        //System.out.println(result);
        return result;
    }
}

public class demo {
    public static void main(String args[]){
        int n1=10;
        int n2=20;
        //int result = n1+n2;
       // System.out.println(result);
       calculator c1 = new calculator();
       int result = c1.add(n1,n2);
       System.out.println(result);
    }
    
}
