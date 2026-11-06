package model;

public abstract class Payment{
    public abstract void pay(double amount);

    public void paymentMessage(){
        System.out.println("Payment processed");
    }
}