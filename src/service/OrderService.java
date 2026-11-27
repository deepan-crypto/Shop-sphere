package service;

import payment.PaymentGateway;

public class OrderService{
private PaymentGateway payment;

    public OrderService(PaymentGateway payment){
       this.payment=payment;


    }
    public void placeOrder(double amount){
        System.out.println("Order placed SuccessFully");
        payment.pay(amount);
    }
}