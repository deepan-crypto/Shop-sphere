package payment;

public interface PaymentGateway {
    void pay(double amount);

default void paymentStatus() {
    System.out.println("Payment processing...");
}

static void showSupportedPayments(){
    System.out.println("Supported payments  : UPI,Card,Cash on Deleivery");

}
}