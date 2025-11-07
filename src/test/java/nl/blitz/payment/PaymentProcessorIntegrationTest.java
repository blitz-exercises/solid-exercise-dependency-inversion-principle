package nl.blitz.payment;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration test for the complete payment processing flow.
 * 
 * IMPORTANT: This test class should remain UNTOUCHED during refactoring exercises.
 * The PaymentProcessorService interface defines the public API contract that must be maintained.
 */
class PaymentProcessorIntegrationTest {
    
    private PaymentProcessorService paymentProcessor;
    
    @BeforeEach
    void setUp() {
        paymentProcessor = new PaymentProcessor();
    }
    
    @Test
    void testProcessPaymentWithPayPal() {
        // Given
        User user = new User("user1", "John Doe", "john@example.com");
        double amount = 100.0;
        
        // When
        PaymentResult result = paymentProcessor.processPayment(user, amount, "paypal");
        
        // Then
        assertTrue(result.isSuccess());
        assertNotNull(result.getPayment());
        assertEquals("paypal", result.getPayment().getGatewayType());
        assertEquals(amount, result.getPayment().getAmount());
        assertEquals("completed", result.getPayment().getStatus());
        assertTrue(result.getMessage().contains("PayPal"));
    }
    
    @Test
    void testProcessPaymentWithStripe() {
        // Given
        User user = new User("user2", "Jane Smith", "jane@example.com");
        double amount = 250.50;
        
        // When
        PaymentResult result = paymentProcessor.processPayment(user, amount, "stripe");
        
        // Then
        assertTrue(result.isSuccess());
        assertNotNull(result.getPayment());
        assertEquals("stripe", result.getPayment().getGatewayType());
        assertEquals(250.50, result.getPayment().getAmount());
        assertEquals("completed", result.getPayment().getStatus());
        assertTrue(result.getMessage().contains("Stripe"));
    }
    
    @Test
    void testProcessPaymentWithUnknownGateway() {
        // Given
        User user = new User("user3", "Bob Johnson", "bob@example.com");
        double amount = 50.0;
        
        // When
        PaymentResult result = paymentProcessor.processPayment(user, amount, "unknown");
        
        // Then
        assertFalse(result.isSuccess());
        assertTrue(result.getMessage().contains("Unknown gateway"));
    }
    
    @Test
    void testRefundPaymentWithPayPal() {
        // Given
        String paymentId = "paypal_refund_test_123";
        
        // When
        PaymentResult result = paymentProcessor.refundPayment(paymentId, "paypal");
        
        // Then
        assertTrue(result.isSuccess());
        assertNotNull(result.getPayment());
        assertEquals("paypal", result.getPayment().getGatewayType());
        assertEquals("refunded", result.getPayment().getStatus());
        assertTrue(result.getMessage().contains("PayPal"));
    }
    
    @Test
    void testRefundPaymentWithStripe() {
        // Given
        String paymentId = "stripe_refund_test_456";
        
        // When
        PaymentResult result = paymentProcessor.refundPayment(paymentId, "stripe");
        
        // Then
        assertTrue(result.isSuccess());
        assertNotNull(result.getPayment());
        assertEquals("stripe", result.getPayment().getGatewayType());
        assertEquals("refunded", result.getPayment().getStatus());
        assertTrue(result.getMessage().contains("Stripe"));
    }
    
    @Test
    void testRefundPaymentWithUnknownGateway() {
        // Given
        String paymentId = "unknown_refund_test_789";
        
        // When
        PaymentResult result = paymentProcessor.refundPayment(paymentId, "unknown");
        
        // Then
        assertFalse(result.isSuccess());
        assertTrue(result.getMessage().contains("Unknown gateway"));
    }
    
    @Test
    void testProcessPaymentWithDifferentAmounts() {
        // Given
        User user = new User("user4", "Alice Brown", "alice@example.com");
        
        // When & Then - Small amount
        PaymentResult smallResult = paymentProcessor.processPayment(user, 10.0, "paypal");
        assertTrue(smallResult.isSuccess());
        
        // When & Then - Large amount
        PaymentResult largeResult = paymentProcessor.processPayment(user, 10000.0, "stripe");
        assertTrue(largeResult.isSuccess());
        
        // When & Then - Decimal amount
        PaymentResult decimalResult = paymentProcessor.processPayment(user, 99.99, "paypal");
        assertTrue(decimalResult.isSuccess());
        assertEquals(99.99, decimalResult.getPayment().getAmount());
    }
    
    @Test
    void testPaymentResultContainsUserInformation() {
        // Given
        User user = new User("user5", "Charlie Wilson", "charlie@example.com");
        double amount = 75.25;
        
        // When
        PaymentResult result = paymentProcessor.processPayment(user, amount, "stripe");
        
        // Then
        assertTrue(result.isSuccess());
        assertEquals(user.getId(), result.getPayment().getUserId());
    }
}



