
package homework2.state;

public class DeliveredState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("Error: Order is already completed!");
    }

    @Override
    public void ship(Order order) {
        System.out.println("Error: Cannot ship a delivered order!");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Error: Order is already delivered!");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Error: Cannot cancel a delivered order!");
    }
}
