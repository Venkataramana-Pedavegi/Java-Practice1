public class addition3 {
    int a,b,c,d,res;
    addition3(int a){
        this.a=a;
        res=a;
    }
    addition3(int a,int b){
        this.a=a;
        this.b=b;
        res=a+b;
    }
    addition3(int a,int b,int c){
        this.a=a;
        this.b=b;
        this.c=c;
        res=a+b+c;
    }
    addition3(int a,int b,int c,int d){
        this.a=a;
        this.b=b;
        this.c=c;
        this.d=d;
        res=a+b+c+d;
    }
    void diplay(){
        System.out.println("Result:"+res);
       
    }
}
 class Subration1 {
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
} class multiplication {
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
 class div {
     int a,b,c,d,res;
    div(int a){
        this.a=a;
        res=a;
    }
    div(int a,int b){
        this.a=a;
        this.b=b;
        res=a/b;
    }
    div(int a,int b,int c){
        this.a=a;
        this.b=b;
        this.c=c;
        res=a/b/c;
    }
    div(int a,int b,int c,int d){
        this.a=a;
        this.b=b;
        this.c=c;
        this.d=d;
        res=a/b/c/d;
    }
    void diplay(){
        System.out.println("Result:"+res);
       
    }
}
 class mod {
    int a,b,c,d,res;
    mod(int a){
        this.a=a;
        res=a;
    }
    mod(int a,int b){
        this.a=a;
        this.b=b;
        res=a%b;
    }
    mod(int a,int b,int c){
        this.a=a;
        this.b=b;
        this.c=c;
        res=a%b%c;
    }
    mod(int a,int b,int c,int d){
        this.a=a;
        this.b=b;
        this.c=c;
        this.d=d;
        res=a%b%c%d;
    }
    void diplay(){
        System.out.println("Result:"+res);
       
    }
}
class main1{
    public static void main(String[] args) {
        Addition2 a1=new Addition2(5);
        Addition2 a2=new Addition2(5,7);
        Addition2 a3=new Addition2(5,7,8);
        Addition2 a4=new Addition2(52,7,40,67);
        Subration1 s1=new Subration1(5);
        Subration1 s2=new Subration1(5,7);
        Subration1 s3=new Subration1(5,7,8);
        Subration1 s4=new Subration1(52,7,40,67);

        multiplication mu1=new multiplication(5);
        multiplication mu2=new multiplication(5,7);
        multiplication mu3=new multiplication(5,7,8);
        multiplication mu4=new multiplication(52,7,40,67);

        div d1=new div(5);
        div d2=new div(50,7);
        div d3=new div(500,70,8);
        div d4=new div(52000,786,40,6);

        mod m1=new mod(5);
        mod m2=new mod(50,7);
        mod m3=new mod(500,70,8);
        mod m4=new mod(52000,786,40,6);
        a1.diplay();
        a2.diplay();
        a3.diplay();
        a4.diplay();

        s1.diplay();
        s2.diplay();
        s3.diplay();
        s4.diplay();

        mu1.diplay();
        mu2.diplay();
        mu3.diplay();
        mu4.diplay();

        d1.diplay();
        d2.diplay();
        d3.diplay();
        d4.diplay();

        m1.diplay();
        m2.diplay();
        m3.diplay();
        m4.diplay();

       


    }
}


    


    


