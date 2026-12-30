public class Bank {
    void print1(){
        float interest =6;
        System.out.println("Bank interest rate is:"+interest);
    }
}
class Sbi extends Bank{
    void print(){
        float interest=7.5f;
        System.out.println("SBI interest is:"+interest);
    }
}
class Hdfc extends Bank{
    void print(){
        float interest=7.8f;
        System.out.println("Hdfc interest is:"+interest);
    }
}
class Union extends Bank{
    void print(){
        float interest=6.8f;
        System.out.println("Union interest is:"+interest);
    }
}
class Demo1{
    public static void main(String[] args) {
        //Bank b1=new Bank();
        Sbi s1=new Sbi();
        Hdfc h1=new Hdfc();
        Union u1=new Union();
        s1.print1();
        s1.print();
        h1.print();
        u1.print();
    }
}
