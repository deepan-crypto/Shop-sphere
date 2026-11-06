package payment;

public class CardPayment implements PaymentGateway {

    @Override
    public void pay(double amount) {
        System.out.println("Paid using Card: ₹" + amount);
    }
}