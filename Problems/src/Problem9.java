import java.util.*;

public class Problem9 {
    public List<int[]> findTwoSum(int[] amounts, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        List<int[]> pairs = new ArrayList<>();
        for (int amount : amounts) {
            int complement = target - amount;
            if (map.containsKey(complement)) {
                pairs.add(new int[]{complement, amount});
            }
            map.put(amount, amount);
        }
        return pairs;
    }
}