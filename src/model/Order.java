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
 }

 public void addItem(OrderItem item) {
   items.add(item);
}

}