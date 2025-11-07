package nl.blitz.payment;

import java.util.logging.Logger;

/**
 * Payment processor that violates the Dependency Inversion Principle.
 * 
 * PROBLEMS:
 * - Directly instantiates concrete gateway implementations (PayPalGateway, StripeGateway)
 * - High-level module (PaymentProcessor) depends on low-level modules (gateway classes)
 * - Adding a new gateway requires modifying this class
 * - Hard to test because dependencies are hard-coded
 * 
 * YOUR TASK:
 * 1. First, try adding Google Pay gateway - notice how painful it is
 * 2. Then refactor to follow DIP by extracting a PaymentGateway interface
 * 3. Finally, add ApplePay gateway - see how easy it becomes!
 */
public class PaymentProcessor implements PaymentProcessorService {
    private static final Logger logger = Logger.getLogger(PaymentProcessor.class.getName());
    
    // VIOLATION: Direct dependency on concrete implementations
    private final PayPalGateway payPalGateway;
    private final StripeGateway stripeGateway;
    
    public PaymentProcessor() {
        // VIOLATION: Creating concrete instances directly
        // High-level module should not depend on low-level modules
        this.payPalGateway = new PayPalGateway();
        this.stripeGateway = new StripeGateway();
        logger.info("PaymentProcessor initialized with PayPal and Stripe gateways");
    }
    
    @Override
    public PaymentResult processPayment(User user, double amount, String gatewayType) {
        logger.info("Processing payment: $" + amount + " for user: " + user.getEmail() + " via " + gatewayType);
        
        // VIOLATION: Using concrete classes directly
        // Adding a new gateway requires modifying this method
        if ("paypal".equalsIgnoreCase(gatewayType)) {
            return payPalGateway.processPayment(user, amount);
        } else if ("stripe".equalsIgnoreCase(gatewayType)) {
            return stripeGateway.processPayment(user, amount);
        } else {
            logger.warning("Unknown gateway type: " + gatewayType);
            return new PaymentResult(false, "Unknown gateway type: " + gatewayType, null);
        }
    }
    
    @Override
    public PaymentResult refundPayment(String paymentId, String gatewayType) {
        logger.info("Processing refund for payment: " + paymentId + " via " + gatewayType);
        
        // VIOLATION: Using concrete classes directly
        // Adding a new gateway requires modifying this method
        if ("paypal".equalsIgnoreCase(gatewayType)) {
            return payPalGateway.refundPayment(paymentId);
        } else if ("stripe".equalsIgnoreCase(gatewayType)) {
            return stripeGateway.refundPayment(paymentId);
        } else {
            logger.warning("Unknown gateway type: " + gatewayType);
            return new PaymentResult(false, "Unknown gateway type: " + gatewayType, null);
        }
    }
}



