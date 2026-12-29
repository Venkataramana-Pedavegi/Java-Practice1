public class div {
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
class main1{
    public static void main(String[] args) {
        div a1=new div(5);
        div a2=new div(50,7);
        div a3=new div(500,70,8);
        div a4=new div(52000,786,40,6);
        a1.diplay();
        a2.diplay();
        a3.diplay();
        a4.diplay();



    }
}


    

