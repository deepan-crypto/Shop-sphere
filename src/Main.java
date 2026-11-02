import java.util.*;
import model.Product;
class Main{
    public static void main(String[] args){
        Product p1=new Product(1,"watch",500,12);

        p1.displayProuct();

   System.out.println(p1.getProductId());
System.out.println(p1.getProductName());
        p1.setStockQuantity(112);
        p1.setPrice(1200);


        p1.setPrice(-500);
p1.setStockQuantity(-10);

p1.displayProduct();

    }
}