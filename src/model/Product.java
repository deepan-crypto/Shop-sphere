package model;
import java.util.*;

public class Product{
   private int productId;
   private String productName;
   private double price;
   private int stockQuantity;

   
   public Product(int productId,String productName,double price,int stockQuantity)
   {
    this.productId=productId;
    this.productName=productName;
    this.price=price;
    this.stockQuantity=stockQuantity;
   }
   
   public void displayProuct(){
    System.out.println("Product id" +productId);
    System.out.println("Product Name"+productName);
    System.out.println("price"+price);
    System.out.println("stock Quantity"+stockQuantity);

   }
   public int getProductId(){
    return productId;
   }
   public String getProductName(){
    return productName;
   }
   public double  getPrice(){
    return price;
   }
   public void setPrice(double amount){
          if(amount<0){
            System.out.println("Amount cant be negative");
  return;
          }
          this.price=amount;

}

   public void setStockQuantity(int qty){
          if(qty<0){
            System.out.println("Amount cant be negative");
  return;
          }
          this.stockQuantity=qty;

}


}














/*

Encapsulation is a core concept in object-oriented programming (OOP) that bundles data (variables) and behavior (methods) into a single unit, such as a class, while restricting direct access to the internal state.

How Encapsulation Works

• Data Hiding: Internal fields are declared as private so external code cannot modify them directly.
• Controlled Access: Public methods—commonly called getters (to read data) and setters (to modify data)—provide a safe interface to interact with the object.
• Validation: Setter methods can check data before saving it (for example, stopping a negative number from being set as a bank balance or age).

Key Benefits

• Data Security: Prevents accidental or unauthorized changes to an object's internal variables.
• Flexibility & Maintenance: You can change how a class works internally without breaking other parts of the program that use it.
• Organization: Keeps related data and functions neatly grouped together. */