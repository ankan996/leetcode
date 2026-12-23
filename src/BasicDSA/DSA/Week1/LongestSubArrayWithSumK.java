package BasicDSA.DSA.Week1;

import java.util.HashMap;

public class LongestSubArrayWithSumK {
    public static void main(String[] args) {

    }

    public static int longestSubarray(int[] nums, int k) {
        // edge case check
        if (nums == null || nums.length == 0) return 0;

        // initiate hashmap
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int runningSum = 0;
        int maxLength = 0;

        for (int i = 0; i < nums.length; i++) {
            runningSum = runningSum + nums[i];
            // calculate length
            if (map.containsKey(runningSum - k)) {
                int length = i - map.get(runningSum - k);
                maxLength = Math.max(maxLength, length);
            }

            // only store in the map - if not already present
            // we want the earliest index for maximum length
            if (!map.containsKey(runningSum)) {
                map.put(runningSum, i);
            }
        }
        return maxLength;
    }
}