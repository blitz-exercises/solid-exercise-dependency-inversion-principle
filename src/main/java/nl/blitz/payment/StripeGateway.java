package nl.blitz.payment;

import java.util.UUID;
import java.util.logging.Logger;

/**
 * Stripe payment gateway implementation. This is a concrete implementation that will be refactored
 * to implement a PaymentGateway interface.
 */
public class StripeGateway implements PaymentGateway {
    private static final Logger logger = Logger.getLogger(StripeGateway.class.getName());

    public PaymentResult processPayment(User user, double amount) {
        logger.info(
                "Processing Stripe payment for user: " + user.getEmail() + ", amount: $" + amount);

        // Simulate Stripe API call
        String paymentId = "stripe_" + UUID.randomUUID().toString();
        Payment payment = new Payment(paymentId, user.getId(), amount, "stripe", "completed");

        logger.info("Stripe payment processed successfully: " + paymentId);
        return new PaymentResult(true, "Payment processed via Stripe", payment);
    }

    public PaymentResult refundPayment(String paymentId) {
        logger.info("Processing Stripe refund for payment: " + paymentId);

        // Simulate Stripe refund API call
        Payment refundedPayment = new Payment(paymentId, "", 0.0, "stripe", "refunded");

        logger.info("Stripe refund processed successfully: " + paymentId);
        return new PaymentResult(true, "Refund processed via Stripe", refundedPayment);
    }
}


