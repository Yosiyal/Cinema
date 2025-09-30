package cinema;

public class Payment {
    private double amount;
    private String method; // Cash, E-Wallet, Card
    private boolean success;

    public Payment(double amount, String method) {
        this.amount = amount;
        this.method = method;
        this.success = true; // simulasi: selalu berhasil
    }

    public double getAmount() { return amount; }
    public String getMethod() { return method; }
    public boolean isSuccess() { return success; }

    @Override
    public String toString() {
        return "Payment: Rp" + amount + " via " + method + (success ? " (Success)" : " (Failed)");
    }
}
