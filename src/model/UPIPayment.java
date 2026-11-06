package model;
public class UPIPayment extends Payment{
    @Override
    public void pay(double amount){
        System.out.println("Payment using upi : $"+amount);

    }
}