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
}