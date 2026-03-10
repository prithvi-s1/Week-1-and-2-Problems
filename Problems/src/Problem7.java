import java.util.*;

public class Problem7 {
    private Map<String, Integer> frequencies = new HashMap<>();

    public void update(String query) {
        frequencies.put(query, frequencies.getOrDefault(query, 0) + 1);
    }

    public List<String> search(String prefix) {
        PriorityQueue<String> pq = new PriorityQueue<>((a, b) -> frequencies.get(b) - frequencies.get(a));
        for (String key : frequencies.keySet()) {
            if (key.startsWith(prefix)) pq.add(key);
        }
        List<String> results = new ArrayList<>();
        while (!pq.isEmpty() && results.size() < 10) results.add(pq.poll());
        return results;
    }
}