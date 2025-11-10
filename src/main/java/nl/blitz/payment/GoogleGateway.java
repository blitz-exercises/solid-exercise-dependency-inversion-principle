package nl.blitz.payment;

import java.util.UUID;
import java.util.logging.Logger;

public class GoogleGateway implements PaymentGateway {
    private static final Logger logger = Logger.getLogger(StripeGateway.class.getName());

    public PaymentResult processPayment(User user, double amount) {
        logger.info(
                "Processing Google payment for user: " + user.getEmail() + ", amount: $" + amount);

        // Simulate Stripe API call
        String paymentId = "google_" + UUID.randomUUID().toString();
        Payment payment = new Payment(paymentId, user.getId(), amount, "google", "completed");

        logger.info("Google payment processed successfully: " + paymentId);
        return new PaymentResult(true, "Payment processed via Google", payment);
    }

    public PaymentResult refundPayment(String paymentId) {
        logger.info("Processing Google refund for payment: " + paymentId);

        // Simulate Stripe refund API call
        Payment refundedPayment = new Payment(paymentId, "", 0.0, "google", "refunded");

        logger.info("Google refund processed successfully: " + paymentId);
        return new PaymentResult(true, "Refund processed via Google", refundedPayment);
    }

}
