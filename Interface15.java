interface Payment{
    void amount();
}
abstract class Balance implements Payment{
    public void amount(){
        System.out.println("Parent class");
    }
}
class OnlinePayment extends Balance{
    void OnlinePayment(){
         amount();
         System.out.println("transaction through OnlinePayment");
    }
}
class CashPayment extends Balance{
    void CashPayment(){
        amount();
        System.out.println("CashPayment");
    }
}
public class Interface15 {
    public static void main(String[] args) {
        Balance b1=new OnlinePayment();
         Balance b2=new CashPayment();
         OnlinePayment o1=new OnlinePayment();
         CashPayment c1=new CashPayment();
         b1.amount();
         b2.amount();
         o1.OnlinePayment();
         c1.CashPayment();
    }
}
