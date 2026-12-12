import java.util.HashMap;

class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); // Base case: prefix sum 0 ek baar aa chuka hai
        
        int sum = 0;
        int count = 0;
        
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            
            // Kya (sum - k) pehle dekha hai?
            if (map.containsKey(sum - k)) {
                count += map.get(sum - k);
            }
            
            // Current prefix sum ki frequency map mein badhao
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        
        return count;
    }
}
