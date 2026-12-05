class mobile{
    String company;
    int cost;
    static String name;
    public void display(){
        System.out.println(company+" : "+ cost + " : "+ name );
    }
}



public class staticv {
    public static void main(String args[]){
    mobile ob1 = new mobile();
    ob1.company = "Apple"; 
    ob1.cost  =130;
    mobile.name = "SmartPhone";

    mobile ob2 = new mobile();
    ob2.company = "Samsung"; 
    ob2.cost  =110;
    mobile.name = "Phone";

    mobile ob3 = new mobile();
    ob3.company = "IQ"; 
    ob3.cost  =100;
    mobile.name = "Smart";

    mobile.name="Sm";

    ob1.display();
    ob2.display();
    ob3.display();
    }
    
}
