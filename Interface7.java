interface Employee{
    void calculateSalary();
}
abstract class  ParmanentEmployee implements Employee{
     public void calculateSalary(){
        System.out.println("ParmanentEmployee Salary ");
     }
}
abstract class ContractEmployee implements Employee{
    public void calculateSalary(){
        System.out.println("ContractEmployee salary");
    }
}
class ParmanentEmployee1 extends ParmanentEmployee{
      public void Employee2(){
         calculateSalary();
}
}
class ContractEmployee1 extends ContractEmployee{
    public void Employee2(){
        calculateSalary();

    }
}

public class Interface7 {
    public static void main(String[] args) {
        ParmanentEmployee p1 = new ParmanentEmployee1();
        ContractEmployee c1=new ContractEmployee1();
        p1.calculateSalary();
        c1.calculateSalary();
    }
}
