
package homework2.state;

public class CancelledState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("Error: Cannot pay for a cancelled order!");
    }

    @Override
    public void ship(Order order) {
        System.out.println("Error: Cannot ship a cancelled order!");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Error: Cannot deliver a cancelled order!");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Error: Order is already cancelled!");
    }
}
