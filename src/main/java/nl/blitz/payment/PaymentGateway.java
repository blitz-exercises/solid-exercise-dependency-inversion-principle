package nl.blitz.payment;

public interface PaymentGateway {

    public abstract PaymentResult processPayment(User user, double amount);
    public abstract PaymentResult refundPayment(String paymentId);
}
