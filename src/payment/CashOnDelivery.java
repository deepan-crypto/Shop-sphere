package payment;

public class CashOnDelivery implements PaymentGateway {

    @Override
    public void pay(double amount) {
        System.out.println("Pay : $" + amount+" After receiving the product");
    }
}