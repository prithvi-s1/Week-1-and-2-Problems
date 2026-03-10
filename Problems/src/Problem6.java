import java.util.*;

public class Problem6 {
    private static class TokenBucket {
        long tokens;
        long lastRefill;
        long limit = 1000;

        synchronized boolean allow() {
            long now = System.currentTimeMillis();
            if (now - lastRefill > 3600000) {
                tokens = limit;
                lastRefill = now;
            }
            if (tokens > 0) {
                tokens--;
                return true;
            }
            return false;
        }
    }

    private Map<String, TokenBucket> clients = new HashMap<>();

    public boolean checkRateLimit(String clientId) {
        return clients.computeIfAbsent(clientId, k -> new TokenBucket()).allow();
    }
}