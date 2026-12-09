class a{
    public a(){
        System.out.println("obj created");
    }
    public void show(){
        System.out.println("show");
    }
}
public class anonymous1 {
    public static void main(String[] args) {
        new a().show();
        new a().show();

    }

    
}
