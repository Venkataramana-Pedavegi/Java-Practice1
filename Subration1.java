public class Subration1 {
    int a,b,c,d,res;
    Subration1(int a){
        this.a=a;
        res=a;
    }
    Subration1(int a,int b){
        this.a=a;
        this.b=b;
        res=a-b;
    }
    Subration1(int a,int b,int c){
        this.a=a;
        this.b=b;
        this.c=c;
        res=a-b-c;
    }
    Subration1(int a,int b,int c,int d){
        this.a=a;
        this.b=b;
        this.c=c;
        this.d=d;
        res=a-b-c-d;
    }
    void diplay(){
        System.out.println("Result:"+res);
       
    }
}
class main1{
    public static void main(String[] args) {
        Subration1 a1=new Subration1(5);
        Subration1 a2=new Subration1(5,7);
        Subration1 a3=new Subration1(5,7,8);
        Subration1 a4=new Subration1(52,7,40,67);
        a1.diplay();
        a2.diplay();
        a3.diplay();
        a4.diplay();



    }
}
    

