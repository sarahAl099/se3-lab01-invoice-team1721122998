
package homework2.state;

public class ShippedState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("Error: Order is already paid!");
    }

    @Override
    public void ship(Order order) {
        System.out.println("Error: Order is already shipped!");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Order delivered successfully!");
        order.setState(new DeliveredState());
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Error: Cannot cancel after shipping!");
    }
}