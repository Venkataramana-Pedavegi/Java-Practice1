public class helper {
    int id;
    String name;
    double salary;
    void insert(int i,String n,double s){
        id=i;
        name=n;
        salary=s;
        
    }
    void delete(){
        id=0;
        name=null;
        salary=0.0;
    }
    void edit(int i,String n,double s){
        id=i;
        name=n;
        salary=s;
        
    }
    void show(){
        System.out.println("id:"+id);
         System.out.println("name:"+name); 
         System.out.println("salary:"+salary);
    }
}
class driver{
    public static void main(String[] args) {
        helper h1=new helper();
        helper h2=new helper();
        helper h3=new helper();

        h1.insert(1, "ramana",100000);
        h1.show();
        h1.delete();
        h1.show();
        h1.edit(11,"ramya",10000);
        h1.show();

         h2.insert(2, "ramu",6568.9);
        h2.show();
        h2.delete();
        h2.show();
        h2.edit(2,"sai",10000);
        h2.show();

         h3.insert(3, "vamsi",3545.89);
        h3.show();
        h3.delete();
        h3.show();
        h3.edit(5,"ramya",10000);
        h3.show();


    }
}
