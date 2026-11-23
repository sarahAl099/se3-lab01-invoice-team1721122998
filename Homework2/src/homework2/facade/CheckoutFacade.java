package homework2.facade;

import homework2.state.Order;
import homework2.strategy.PaymentContext;

public class CheckoutFacade {

    private InventoryService inventory;
    private ShippingService shipping;
    private NotificationService notification;

    public CheckoutFacade() {
        inventory = new InventoryService();
        shipping = new ShippingService();
        notification = new NotificationService();
    }

    public void placeOrder(Order order, PaymentContext payment, double amount) {

        System.out.println("\n--- CHECKOUT STARTED ---");

        // Validate the order before charging the customer.
        if (order == null) {
            System.out.println("Checkout failed: No order was provided.");
            return;
        }

        if (!"PendingState".equals(order.getStatus())) {
            System.out.println("Checkout failed: Order is not in Pending state.");
            return;
        }

        if (payment == null) {
            System.out.println("Checkout failed: Payment context is missing.");
            return;
        }

        if (!inventory.checkInventory()) {
            System.out.println("Checkout failed.");
            return;
        }

        if (!payment.executePayment(amount)) {
            System.out.println("Checkout failed: Payment method not selected.");
            return;
        }

        order.pay();

        shipping.prepareShipping();
        order.ship();

        notification.sendNotification();

        System.out.println("--- CHECKOUT COMPLETED ---");
    }
}