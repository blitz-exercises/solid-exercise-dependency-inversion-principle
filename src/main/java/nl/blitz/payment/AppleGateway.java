package nl.blitz.payment;

import java.util.UUID;
import java.util.logging.Logger;

public class AppleGateway implements PaymentGateway {
    private static final Logger logger = Logger.getLogger(StripeGateway.class.getName());

    public PaymentResult processPayment(User user, double amount) {
        logger.info(
                "Processing Apple payment for user: " + user.getEmail() + ", amount: $" + amount);

        // Simulate Stripe API call
        String paymentId = "apple_" + UUID.randomUUID().toString();
        Payment payment = new Payment(paymentId, user.getId(), amount, "apple", "completed");

        logger.info("Apple payment processed successfully: " + paymentId);
        return new PaymentResult(true, "Payment processed via Apple", payment);
    }

    public PaymentResult refundPayment(String paymentId) {
        logger.info("Processing Apple refund for payment: " + paymentId);

        // Simulate Stripe refund API call
        Payment refundedPayment = new Payment(paymentId, "", 0.0, "apple", "refunded");

        logger.info("Apple refund processed successfully: " + paymentId);
        return new PaymentResult(true, "Refund processed via Apple", refundedPayment);
    }
}
