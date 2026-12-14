import java.util.*;

class Solution {
    public int[][] merge(int[][] intervals) {
        // Step 1: Start time (index 0) ke hisaab se sort karo
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        
        List<int[]> res = new ArrayList<>();
        res.add(intervals[0]); // Pehla interval daal do
        
        for (int i = 1; i < intervals.length; i++) {
            int[] last = res.get(res.size() - 1); // Result ka aakhri interval
            int[] curr = intervals[i];            // Current interval
            
            if (curr[0] <= last[1]) {
                // Overlap mila -> end ko max par update karo
                last[1] = Math.max(last[1], curr[1]);
            } else {
                // Koi overlap nahi -> naya interval add karo
                res.add(curr);
            }
        }
        
        return res.toArray(new int[res.size()][]);
    }
}