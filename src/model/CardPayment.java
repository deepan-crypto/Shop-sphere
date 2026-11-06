package model;

public class CardPayment extends Payment{
    @Override
    public void pay(double amount){
        System.out.println("Payment using Card Payment : $"+amount);

    }
}