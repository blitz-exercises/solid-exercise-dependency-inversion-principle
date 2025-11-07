package nl.blitz.payment;

/**
 * Represents the result of a payment operation.
 * This is a simple data class that remains unchanged during refactoring.
 */
public final class PaymentResult {
    private final boolean success;
    private final String message;
    private final Payment payment;
    
    public PaymentResult(boolean success, String message, Payment payment) {
        this.success = success;
        this.message = message;
        this.payment = payment;
    }
    
    public boolean isSuccess() {
        return success;
    }
    
    public String getMessage() {
        return message;
    }
    
    public Payment getPayment() {
        return payment;
    }
}



