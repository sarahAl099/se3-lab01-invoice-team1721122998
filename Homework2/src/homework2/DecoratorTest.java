
package homework2;

import homework2.decorator.*;

public class DecoratorTest {

    public static void main(String[] args) {

        OrderService service =
                new LoggingDecorator(
                        new CachingDecorator(
                                new BasicOrderService()
                        )
                );

        System.out.println("First request:");
        System.out.println(service.getOrderDetails(101));

        System.out.println("\nSecond request:");
        System.out.println(service.getOrderDetails(101));
    }
}

