package nl.blitz.payment;

import java.util.UUID;
import java.util.logging.Logger;

/**
 * PayPal payment gateway implementation. This is a concrete implementation that will be refactored
 * to implement a PaymentGateway interface.
 */
public class PayPalGateway implements PaymentGateway {
    private static final Logger logger = Logger.getLogger(PayPalGateway.class.getName());

    public PaymentResult processPayment(User user, double amount) {
        logger.info(
                "Processing PayPal payment for user: " + user.getEmail() + ", amount: $" + amount);

        // Simulate PayPal API call
        String paymentId = "paypal_" + UUID.randomUUID().toString();
        Payment payment = new Payment(paymentId, user.getId(), amount, "paypal", "completed");

        logger.info("PayPal payment processed successfully: " + paymentId);
        return new PaymentResult(true, "Payment processed via PayPal", payment);
    }

    public PaymentResult refundPayment(String paymentId) {
        logger.info("Processing PayPal refund for payment: " + paymentId);

        // Simulate PayPal refund API call
        Payment refundedPayment = new Payment(paymentId, "", 0.0, "paypal", "refunded");

        logger.info("PayPal refund processed successfully: " + paymentId);
        return new PaymentResult(true, "Refund processed via PayPal", refundedPayment);
    }
}


