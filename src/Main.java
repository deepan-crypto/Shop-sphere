import model.Product;
import model.User;
import model.Customer;

class Main{
    public static void main(String[] args){
//         Product p1=new Product(1,"watch",500,12);

//         p1.displayProuct();

//    System.out.println(p1.getProductId());
// System.out.println(p1.getProductName());
//         p1.setStockQuantity(112);
//         p1.setPrice(1200);


//         p1.setPrice(-500);
// p1.setStockQuantity(-10);

// p1.displayProduct();

Customer c1 = new Customer(
    101,
    "Deepan",
    "deepan@gmail.com",
    "password123",
    "Coimbatore",
    "9876543210"
);
c1.displayCustomer();
c1.displayRole();
    }
}