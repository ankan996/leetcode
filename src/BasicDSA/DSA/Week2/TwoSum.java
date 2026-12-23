package BasicDSA.DSA.Week2;

import java.util.Arrays;
import java.util.HashMap;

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
        // edge case check
        if (nums == null || nums.length < 2) return new int[]{};

        HashMap<Integer, Integer> map = new HashMap<>();

        // core engine starts
        for (int i = 0; i < nums.length; i++) {
            int complement = (target - nums[i]);
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            } else {
                map.put(nums[i], i);
            }
        }
        // core engine ends
        return new int[] {-1, -1};
    }
}
