package homework2.strategy;

public class PaymentContext {
    private PaymentStrategy strategy;

    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public boolean executePayment(double amount) {
        if (strategy == null) {
            System.out.println("Please select a payment method!");
            return false;
        }

        strategy.pay(amount);
        return true;
    }
}
