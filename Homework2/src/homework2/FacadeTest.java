
package homework2;

import homework2.state.Order;
import homework2.strategy.PaymentContext;
import homework2.strategy.CardPayment;
import homework2.facade.CheckoutFacade;

public class FacadeTest {

    public static void main(String[] args) {

        Order order = new Order();

        PaymentContext payment = new PaymentContext();
        payment.setPaymentStrategy(new CardPayment());

        CheckoutFacade checkout = new CheckoutFacade();

        checkout.placeOrder(order, payment, 500);

        System.out.println("Final order status: " + order.getStatus());
    }
}
