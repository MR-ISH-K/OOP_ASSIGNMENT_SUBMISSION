package core;

public class Payment {

    private String paymentId;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;

    public Payment() {
        paymentId     = "PAY000";
        amount        = 0.0;
        paymentMethod = "Cash";
        paymentStatus = "Pending";
    }

    public Payment(String paymentId, double amount, String paymentMethod) {
        this.paymentId     = paymentId;
        this.amount        = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = "Pending";
    }

    public String getPaymentId()     { return paymentId; }
    public double getAmount()        { return amount; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getPaymentStatus() { return paymentStatus; }

    public void setPaymentId(String paymentId)         { this.paymentId = paymentId; }
    public void setAmount(double amount)               { this.amount = amount; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public void processPayment() {
        paymentStatus = "Completed";
        System.out.println("Payment " + paymentId + " of $" + amount
                         + " via " + paymentMethod + " -> SUCCESS.");
    }

    @Override
    public String toString() {
        return "Payment[ ID: " + paymentId
             + " | Amount: $" + amount
             + " | Method: " + paymentMethod
             + " | Status: " + paymentStatus + " ]";
    }
}
