import model.Product;
import model.User;
import model.Customer;
import model.Admin;
import payment.PaymentGateway;
import payment.CardPayment;
import payment.UPIPayment;
import payment.CashOnDelivery;
import payment.ReceiptGenerator;
import service.OrderService;
import model.OrderItem;
import model.Order;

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

// User u1 = new Customer(
//     101,
//     "Deepan",
//     "deepan@gmail.com",
//     "password123",
//     "Coimbatore",
//     "9876543210"
// );
//         User u2 = new Admin(
//     102, "Arun", "arun@gmail.com",
//     "pass456", "IT", "System Administrator"
// );

//         //User u1 = new Customer();
// //u1.displayCustomer();
// u1.displayRole();
// u2.displayRole();

// Payment p1=new CardPayment();
// Payment p2=new UPIPayment();

// p1.pay(1200);
// p1.paymentMessage();

// p2.pay(3400);
// p2.paymentMessage();
        
//           PaymentGateway  p1 = new CardPayment();
//      p1.pay(1200);

//      PaymentGateway p2 = new UPIPayment();
//         p2.pay(3400);

//           PaymentGateway p3 = new CashOnDelivery();
//         p3.pay(2500);

//         PaymentGateway payment = new UPIPayment();

// payment.pay(1500);
// payment.paymentStatus(); 

// PaymentGateway.showSupportedPayments();

// PaymentGateway gateway = new CardPayment();

// OrderService order = new OrderService(gateway);

// order.placeOrder(3400);

// Product watch = new Product(1, "Watch", 500, 12);

// OrderItem item = new OrderItem(watch, 3);

// watch.setPrice(700);

// System.out.println(item.getUnitPrice());
// System.out.println(item.calculateSubtotal());
// System.out.println(watch.getPrice());
Product watch = new Product(1, "Watch", 500, 10);
Product keyboard = new Product(2, "Keyboard", 1000, 5);

Customer customer = new Customer(
    1, "Deepan", "deepan@gmail.com",
    "12345", "Coimbatore", "9876543210"
);

Order order = new Order(101, customer);

OrderItem item1 = new OrderItem(watch, 3);
OrderItem item2 = new OrderItem(keyboard, 2);

order.addItem(item1);
order.addItem(item2);

order.displayOrder();


Cart cart = customer.getCart();

Product watch = new Product(1, "Watch", 500, 10);

CartItem item = new CartItem(watch, 2);

cart.addItem(item);

cart.displayCart();

    }
}