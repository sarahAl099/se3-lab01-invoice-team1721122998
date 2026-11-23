
package homework2;

import homework2.strategy.*;
import homework2.adapter.PayPalAdapter;

public class PaymentTest {

    public static void main(String[] args) {

        PaymentContext context = new PaymentContext();

        // First payment method
        context.setPaymentStrategy(new CardPayment());
        context.executePayment(500);

        // Second payment method
        context.setPaymentStrategy(new CashOnDelivery());
        context.executePayment(500);

        // Third payment method
        context.setPaymentStrategy(new PayPalAdapter());
        context.executePayment(500);

    }
}
