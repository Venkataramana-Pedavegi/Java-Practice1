public class multiplication {
    int a,b,c,d,res;
    multiplication(int a){
        this.a=a;
        res=a;
    }
    multiplication(int a,int b){
        this.a=a;
        this.b=b;
        res=a*b;
    }
    multiplication(int a,int b,int c){
        this.a=a;
        this.b=b;
        this.c=c;
        res=a*b*c;
    }
    multiplication(int a,int b,int c,int d){
        this.a=a;
        this.b=b;
        this.c=c;
        this.d=d;
        res=a*b*c*d;
    }
    void diplay(){
        System.out.println("Result:"+res);
       
    }
}
class main1{
    public static void main(String[] args) {
        multiplication a1=new multiplication(5);
        multiplication a2=new multiplication(5,7);
        multiplication a3=new multiplication(5,7,8);
        multiplication a4=new multiplication(52,7,40,67);
        a1.diplay();
        a2.diplay();
        a3.diplay();
        a4.diplay();



    }
}

