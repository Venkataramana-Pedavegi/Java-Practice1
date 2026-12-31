interface Bank{
    void getBalance();
}
abstract class Account implements Bank{
    String Name,Number;
    float Bal;
    Account(String Name, String Number, float Bal ){
        this.Name=Name;
        this.Number=Number;
        this.Bal=Bal;
    }
    public void getBalance(){
        System.out.println("Account Name:"+Name);
        System.out.println("Account Number:"+Number);
        System.out.println("Account Bal:"+Bal);
    }
}
class Details extends Account{
    Details(String Name, String Number, float Bal ){
        super(Name, Number, Bal);
    }
}
public class Interface9 {
    public static void main(String[] args) {
        Account a1=new Details("chinni","11986493SA",10000.76f);
        a1.getBalance();
}
}
    

