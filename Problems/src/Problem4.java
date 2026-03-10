import java.util.*;

public class Problem4 {
    private Map<String, Set<String>> ngramMap = new HashMap<>();

    public void indexDocument(String docId, String text, int n) {
        String[] words = text.split("\\s+");
        for (int i = 0; i <= words.length - n; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < n; j++) sb.append(words[i + j]).append(" ");
            ngramMap.computeIfAbsent(sb.toString().trim(), k -> new HashSet<>()).add(docId);
        }
    }

    public Map<String, Integer> analyze(String text, int n) {
        Map<String, Integer> matches = new HashMap<>();
        String[] words = text.split("\\s+");
        for (int i = 0; i <= words.length - n; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < n; j++) sb.append(words[i + j]).append(" ");
            Set<String> docs = ngramMap.get(sb.toString().trim());
            if (docs != null) {
                for (String docId : docs) matches.put(docId, matches.getOrDefault(docId, 0) + 1);
            }
        }
        return matches;
    }
}