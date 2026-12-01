package model;

import java.util.ArrayList;

public class Cart {
    private ArrayList<CartItem> items;
    private Customer customer;


    public Cart(Customer customer){
        this.customer=customer;
        items = new ArrayList<>();
 
    }

    public void addItem(CartItem item) {
   items.add(item);
 }

 public void removeItem(CartItem item) {
    items.remove(item);
}

public double calculateCartTotal() {
    double total=0.0;
    for(CartItem item:items){
total += item.calculateSubtotal();
    }
    return total;
}

public void displayCart() {
    System.out.println("Customer: " + customer.getName());
    for (CartItem item : items) {
        System.out.println("Product: " + item.getProduct().getProductName());
        System.out.println("Quantity: " + item.getQuantity());
        System.out.println("Unit Price: " + item.getProduct().getPrice());
        System.out.println("Subtotal: " + item.calculateSubtotal());
    }
    System.out.println("Cart Total: " + calculateCartTotal());
}


public Order convertToOrder(int orderId) {

    Order order = new Order(orderId, customer);

    for (CartItem item : items) {

        OrderItem orderItem = new OrderItem(
            item.getProduct(),
            item.getQuantity()
        );

        order.addItem(orderItem);
    }
   public void clearCart() {
    items.clear();
}
    return order;
}
   


}
