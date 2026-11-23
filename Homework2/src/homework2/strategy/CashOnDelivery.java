
package homework2.strategy;

public class CashOnDelivery implements PaymentStrategy {

    @Override
    public void pay(double amount) {

        System.out.println(
            "Payment of " + amount +
            " will be collected on delivery."
        );

    }
}
