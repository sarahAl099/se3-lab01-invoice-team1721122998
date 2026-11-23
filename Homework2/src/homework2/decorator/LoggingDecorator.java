
package homework2.decorator;

public class LoggingDecorator extends OrderServiceDecorator {

    public LoggingDecorator(OrderService wrappedService) {
        super(wrappedService);
    }

    @Override
    public String getOrderDetails(int orderId) {
        System.out.println("[LOG] Requesting details for order " + orderId);

        String result = wrappedService.getOrderDetails(orderId);

        System.out.println("[LOG] Request completed for order " + orderId);

        return result;
    }
}
