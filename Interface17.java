interface Bank{
    void interestRate();
}
 class Sbi implements Bank{
    public void interestRate(){
        System.out.println("SBI interestRate");
    }
}
 class HDFC implements Bank{
    public void interestRate(){
        System.out.println("HDFC interestRate");
}
}
class ICICI implements Bank{
     public void interestRate(){
        System.out.println("ICICI interestRate");
}
}
public class Interface17 {
    public static void main(String[] args) {
        Bank b1=new Sbi();
        Bank b2=new HDFC();
        Bank b3=new ICICI();
        b1.interestRate();
        b2.interestRate();
        b3.interestRate();
    }
}
