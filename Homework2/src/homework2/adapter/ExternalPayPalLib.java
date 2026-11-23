
package homework2.adapter;

public class ExternalPayPalLib {

    public void makeTransaction(double value, String currency) {

        System.out.println(
            "PayPal transaction completed: " +
            value + " " + currency
        );

    }
}
