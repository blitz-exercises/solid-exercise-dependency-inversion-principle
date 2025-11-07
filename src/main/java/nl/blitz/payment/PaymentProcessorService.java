package nl.blitz.payment;

/**
 * Contract for payment processing operations.
 * 
 * IMPORTANT: This interface should remain UNTOUCHED during refactoring exercises.
 * It defines the public API that PaymentProcessor must implement.
 */
public interface PaymentProcessorService {
    
    /**
     * Processes a payment for the given user and amount.
     * 
     * @param user The user making the payment
     * @param amount The payment amount
     * @param gatewayType The type of payment gateway to use ("paypal", "stripe", etc.)
     * @return PaymentResult containing the result of the payment operation
     */
    PaymentResult processPayment(User user, double amount, String gatewayType);
    
    /**
     * Processes a refund for the given payment.
     * 
     * @param paymentId The ID of the payment to refund
     * @param gatewayType The type of payment gateway that was used for the original payment
     * @return PaymentResult containing the result of the refund operation
     */
    PaymentResult refundPayment(String paymentId, String gatewayType);
}



