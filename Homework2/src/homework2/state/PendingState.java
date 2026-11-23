
package homework2.state;

public class PendingState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("Payment successful!");
        order.setState(new PaidState());
    }

    @Override
    public void ship(Order order) {
        System.out.println("Error: Cannot ship before payment!");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Error: Cannot deliver before shipping!");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Order cancelled.");
        order.setState(new CancelledState());
    }
}
