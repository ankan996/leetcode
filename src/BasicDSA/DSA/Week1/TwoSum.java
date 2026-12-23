package BasicDSA.DSA.Week1;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        int[] nums = {1, 6, 2, 10, 3};
        int target = 7;
        int[] result = twoSum(nums, target);
        for (int num : result) {
            System.out.print(num + " ");
        }
    }

    public static int[] twoSum(int[] nums, int target) {
        // edge case
        if (nums == null || nums.length == 0) return new int[]{-1, -1};
        // initiate HashMap
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                // exit and return the pairs immediately
                return new int[]{map.get(complement), i};
            } else {
                map.put(nums[i], i);
            }
        }
        return new int[]{-1, -1};
    }
}