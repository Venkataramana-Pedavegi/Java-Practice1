interface PaymentGateWay{
    void connectToServer();
}
abstract class onlinePayment implements PaymentGateWay{
    public void connectToServer(){
        System.out.println("connectToServer");
    }
    abstract void payment(double amt);
    
}
class CreditCard extends onlinePayment{
    void payment(double amt){
        connectToServer();
        System.out.println("credit card:"+amt);
    }
    
}
class Upi extends onlinePayment{
    void payment(double amt){
        connectToServer();
        System.out.println("Upi:"+amt);
    }
}
public class interface4 {
    public static void main(String[] args) {
        onlinePayment o=new CreditCard();
        onlinePayment O=new Upi();
        o.payment(100.876);
        O.payment(43756.98);
        
    }
    
}
