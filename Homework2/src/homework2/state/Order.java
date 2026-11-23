
package homework2.state;

public class Order {

    private OrderState state;

    public Order() {
        state = new PendingState();
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public void pay() {
        state.pay(this);
    }

    public void ship() {
        state.ship(this);
    }

    public void deliver() {
        state.deliver(this);
    }

    public void cancel() {
        state.cancel(this);
    }

    public String getStatus() {
        return state.getClass().getSimpleName();
    }
}
