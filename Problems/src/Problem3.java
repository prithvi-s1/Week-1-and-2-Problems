import java.util.*;

public class Problem3 {
    private static class Entry {
        String ip;
        long expiry;
        Entry(String ip, long ttl) {
            this.ip = ip;
            this.expiry = System.currentTimeMillis() + (ttl * 1000);
        }
    }

    private Map<String, Entry> cache = new HashMap<>();
    private int hits = 0;
    private int misses = 0;

    public String resolve(String domain) {
        Entry entry = cache.get(domain);
        if (entry != null && System.currentTimeMillis() < entry.expiry) {
            hits++;
            return entry.ip;
        }
        misses++;
        String ip = "127.0.0.1";
        cache.put(domain, new Entry(ip, 300));
        return ip;
    }
}