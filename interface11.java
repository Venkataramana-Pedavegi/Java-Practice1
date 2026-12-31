interface Product{
    void displayProduct();
}
abstract class ProductDetails implements Product{
    String name;
    double cost,rating;
    ProductDetails(String name,double cost,double rating){
        this.name= name;
        this.cost=cost;
        this.rating=rating;
        System.out.println("product details");
    }
    public void displayProduct(){
        System.out.println("Name of the product:"+name);
        System.out.println("cost of the product:"+cost);
        System.out.println("rating of the product:"+rating);
    }
}
class product1 extends ProductDetails{
        public  product1(String name,double cost,double rating){
        super(name,cost,rating);
   }
}
public class interface11 {
    public static void main(String[] args) {
        ProductDetails p1=new product1("laptop",70000.67,5.0);
        p1.displayProduct();
    }
}
