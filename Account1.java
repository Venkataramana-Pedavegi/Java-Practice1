import java.util.Scanner;

public class Account1 {
        float fixedBalance;
     Account1(float fixedBalance){
        this.fixedBalance= fixedBalance;
     }
     void deposit(){
        float amount;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your amount");
        amount=sc.nextFloat();
        fixedBalance=fixedBalance + amount;
        System.out.println("deposited amount:"+fixedBalance );
        sc.close();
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
       sc.close();
    }
    void bankBalance(){
        System.out.println("remaining balance:"+fixedBalance);

    }
}
class bank{
    public static void main(String[] args) {
        
        Account1 a1=new Account1 (1000);
        a1.deposit();
        a1.withdrawal();
        a1.bankBalance();
    }

}


    

