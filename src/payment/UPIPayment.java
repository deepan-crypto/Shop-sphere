package payment;

public class UPIPayment implements PaymentGateway,ReceiptGenerator {

    @Override
    public void pay(double amount) {
        System.out.println("Paid using UPI: $" + amount);
    }

    @Override
    public void generateReceipt(){
        System.out.println("Receipt Generated");
    }
}