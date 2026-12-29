public class Addition2 {
    int a,b,c,d,res;
    Addition2(int a){
        this.a=a;
        res=a;
    }
    Addition2(int a,int b){
        this.a=a;
        this.b=b;
        res=a+b;
    }
    Addition2(int a,int b,int c){
        this.a=a;
        this.b=b;
        this.c=c;
        res=a+b+c;
    }
    Addition2(int a,int b,int c,int d){
        this.a=a;
        this.b=b;
        this.c=c;
        this.d=d;
        res=a+b+c+d;
    }
    void diplay(){
        System.out.println("Result:"+res);
       // System.out.println("double:"+(a+b));
        // System.out.println("triple:"+(a+b+c));
          //System.out.println("multiple:"+(a+b+c+d));
    }
}
class main1{
    public static void main(String[] args) {
        Addition2 a1=new Addition2(5);
        Addition2 a2=new Addition2(5,7);
        Addition2 a3=new Addition2(5,7,8);
        Addition2 a4=new Addition2(52,7,40,67);
        a1.diplay();
        a2.diplay();
        a3.diplay();
        a4.diplay();



    }
}