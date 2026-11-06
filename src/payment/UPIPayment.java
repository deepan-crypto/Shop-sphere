package payment;

public class UPIPayment implements PaymentGateway {

    @Override
    public void pay(double amount) {
        System.out.println("Paid using UPI: $" + amount);
    }
}