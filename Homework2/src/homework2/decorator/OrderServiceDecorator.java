
package homework2.decorator;

public abstract class OrderServiceDecorator implements OrderService {

    protected OrderService wrappedService;

    public OrderServiceDecorator(OrderService wrappedService) {
        this.wrappedService = wrappedService;
    }

    @Override
    public String getOrderDetails(int orderId) {
        return wrappedService.getOrderDetails(orderId);
    }
}
