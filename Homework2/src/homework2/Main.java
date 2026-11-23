
package homework2;

import java.util.Scanner;

import homework2.state.Order;

import homework2.strategy.PaymentContext;
import homework2.strategy.CardPayment;
import homework2.strategy.CashOnDelivery;

import homework2.adapter.PayPalAdapter;

import homework2.facade.CheckoutFacade;

import homework2.decorator.OrderService;
import homework2.decorator.BasicOrderService;
import homework2.decorator.LoggingDecorator;
import homework2.decorator.CachingDecorator;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Order order = null;

        PaymentContext paymentContext = new PaymentContext();

        CheckoutFacade checkoutFacade = new CheckoutFacade();

        OrderService orderService =
                new LoggingDecorator(
                        new CachingDecorator(
                                new BasicOrderService()
                        )
                );

        int orderId = 100;
        boolean running = true;

        while (running) {

            System.out.println("\n========== E-COMMERCE ORDER SYSTEM ==========");
            System.out.println("1. Create Order");
            System.out.println("2. Choose Payment");
            System.out.println("3. Pay / Complete Checkout");
            System.out.println("4. Ship Order");
            System.out.println("5. Deliver Order");
            System.out.println("6. Cancel Order");
            System.out.println("7. Show Order Status");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");

            String input = scanner.nextLine();

            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:
                    order = new Order();
                    orderId++;

                    paymentContext.setPaymentStrategy(null);

                    System.out.println("Order created successfully!");
                    System.out.println("Order ID: " + orderId);
                    System.out.println("Current status: " + order.getStatus());
                    break;

                case 2:

                    if (order == null) {
                        System.out.println("Please create an order first.");
                        break;
                    }

                    System.out.println("\nChoose Payment Method:");
                    System.out.println("1. Credit Card");
                    System.out.println("2. Cash on Delivery");
                    System.out.println("3. PayPal");
                    System.out.print("Your choice: ");

                    String paymentInput = scanner.nextLine();

                    int paymentChoice;

                    try {
                        paymentChoice = Integer.parseInt(paymentInput);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid payment choice.");
                        break;
                    }

                    switch (paymentChoice) {

                        case 1:
                            paymentContext.setPaymentStrategy(new CardPayment());
                            System.out.println("Credit Card selected.");
                            break;

                        case 2:
                            paymentContext.setPaymentStrategy(new CashOnDelivery());
                            System.out.println("Cash on Delivery selected.");
                            break;

                        case 3:
                            paymentContext.setPaymentStrategy(new PayPalAdapter());
                            System.out.println("PayPal selected.");
                            break;

                        default:
                            System.out.println("Invalid payment method.");
                    }
                    break;

                case 3:

                    if (order == null) {
                        System.out.println("Please create an order first.");
                        break;
                    }

                    System.out.println("Starting checkout...");

                    checkoutFacade.placeOrder(
                            order,
                            paymentContext,
                            500.0
                    );
                    break;

                case 4:

                    if (order == null) {
                        System.out.println("Please create an order first.");
                        break;
                    }

                    order.ship();
                    break;

                case 5:

                    if (order == null) {
                        System.out.println("Please create an order first.");
                        break;
                    }

                    order.deliver();
                    break;

                case 6:

                    if (order == null) {
                        System.out.println("Please create an order first.");
                        break;
                    }

                    order.cancel();
                    break;

                case 7:

                    if (order == null) {
                        System.out.println("No order has been created yet.");
                        break;
                    }

                    System.out.println("\n========== ORDER DETAILS ==========");
                    System.out.println("Order ID: " + orderId);
                    System.out.println("Order Status: " + order.getStatus());

                    System.out.println("\nRequesting order details...");
                    System.out.println(orderService.getOrderDetails(orderId));
                    break;

                case 8:

                    running = false;
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid option. Please choose from 1 to 8.");
            }
        }

        scanner.close();
    }
}

