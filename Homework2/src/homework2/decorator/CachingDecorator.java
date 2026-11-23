
package homework2.decorator;

import java.util.HashMap;
import java.util.Map;

public class CachingDecorator extends OrderServiceDecorator {

    private Map<Integer, String> cache = new HashMap<>();

    public CachingDecorator(OrderService wrappedService) {
        super(wrappedService);
    }

    @Override
    public String getOrderDetails(int orderId) {

        if (cache.containsKey(orderId)) {
            System.out.println("[CACHE] Returning cached details for order " + orderId);
            return cache.get(orderId);
        }

        System.out.println("[CACHE] No cached data. Fetching order...");

        String result = wrappedService.getOrderDetails(orderId);

        cache.put(orderId, result);

        return result;
    }
}

