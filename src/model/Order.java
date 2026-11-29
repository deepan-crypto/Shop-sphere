package model;

import java.util.ArrayList;


public class Order{
private int orderId;
private Customer customer;
private ArrayList<OrderItem>items;
private double totalAmount;
private String orderStatus;

public Order(int orderId,Customer customer){
    this.orderId=orderId;
    this.customer=customer;
    this.items=new ArrayList<>();
    totalAmount=0.0;
    orderStatus="Pending";

}
public double calculateTotal() {
     double tot=0.0;

    for(OrderItem item:items){
               tot += item.calculateSubtotal();

    }
    return tot;
 }

 public void addItem(OrderItem item) {
   items.add(item);
}
public void removeItem(OrderItem item) {
  items.remove(item);
}

public void displayOrder() {
    System.out.println("Order ID: " + orderId);
    System.out.println("Customer: " + customer.getName());

    for (OrderItem item : items) {
        System.out.println("Product: " + item.getProduct().getProductName());
        System.out.println("Quantity: " + item.getQuantity());
        System.out.println("Unit Price: " + item.getUnitPrice());
        System.out.println("Subtotal: " + item.calculateSubtotal());
    }

    System.out.println("Total Amount: " + calculateTotal());
    System.out.println("Order Status: " + orderStatus);
}

}