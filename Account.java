import java.util.Scanner;

public class Account {
     float fixedBalance=1000;
     Scanner sc=new Scanner(System.in);
     void deposit(){
        float amount;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your amount");
        amount=sc.nextFloat();
        fixedBalance=fixedBalance + amount;
        System.out.println("deposited amount:"+fixedBalance );
    }
    void withdrawal(){
        float amount;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your amount");
        amount=sc.nextFloat();

        if(amount <=fixedBalance )
        {
            fixedBalance = fixedBalance -amount;
            System.out.println("Withdraw amount:"+amount);
        }
        else{
            System.out.println("insufficient balance");
        }
       
    }
    void bankBalance(){
        System.out.println("remaining balance:"+fixedBalance);

    }
}
class bank{
    public static void main(String[] args) {
        
        Account  a1=new Account ();
        a1.deposit();
        a1.withdrawal();
        a1.bankBalance();
    }

}

