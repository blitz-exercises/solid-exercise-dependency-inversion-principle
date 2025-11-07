package nl.blitz.payment;

/**
 * Represents a payment transaction.
 * This is a simple data class that remains unchanged during refactoring.
 */
public final class Payment {
    private final String id;
    private final String userId;
    private final double amount;
    private final String gatewayType;
    private final String status;
    
    public Payment(String id, String userId, double amount, String gatewayType, String status) {
        this.id = id;
        this.userId = userId;
        this.amount = amount;
        this.gatewayType = gatewayType;
        this.status = status;
    }
    
    public String getId() {
        return id;
    }
    
    public String getUserId() {
        return userId;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public String getGatewayType() {
        return gatewayType;
    }
    
    public String getStatus() {
        return status;
    }
}



