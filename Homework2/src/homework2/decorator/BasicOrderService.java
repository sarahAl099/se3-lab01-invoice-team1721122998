
package homework2.decorator;

public class BasicOrderService implements OrderService {

    @Override
    public String getOrderDetails(int orderId) {
        System.out.println("Fetching order details from the original service...");
        return "Order " + orderId + " details";
    }
}
