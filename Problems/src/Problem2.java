import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Problem2 {
    private Map<String, AtomicInteger> stock = new ConcurrentHashMap<>();
    private Map<String, Queue<Integer>> waitingLists = new ConcurrentHashMap<>();

    public int checkStock(String productId) {
        return stock.getOrDefault(productId, new AtomicInteger(0)).get();
    }

    public synchronized String purchaseItem(String productId, int userId) {
        AtomicInteger count = stock.get(productId);
        if (count != null && count.get() > 0) {
            count.decrementAndGet();
            return "Success";
        }
        waitingLists.computeIfAbsent(productId, k -> new LinkedList<>()).add(userId);
        return "Added to waiting list";
    }
}