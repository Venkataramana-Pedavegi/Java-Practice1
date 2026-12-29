public class mod {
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
        mod a1=new mod(5);
        mod a2=new mod(50,7);
        mod a3=new mod(500,70,8);
        mod a4=new mod(52000,786,40,6);
        a1.diplay();
        a2.diplay();
        a3.diplay();
        a4.diplay();



    }
}


    


    

