
package homework2.adapter;

import homework2.strategy.PaymentStrategy;

public class PayPalAdapter implements PaymentStrategy {

    private ExternalPayPalLib paypal;

    public PayPalAdapter() {

        paypal = new ExternalPayPalLib();

    }

    @Override
    public void pay(double amount) {

        paypal.makeTransaction(amount, "USD");

    }
}
