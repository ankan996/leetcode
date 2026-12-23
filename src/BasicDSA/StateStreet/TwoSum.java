package BasicDSA.StateStreet;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        int[] nums = {2, 11, 5, 10, 7, 8};
        int target = 9;
        int[] result = twoSum(nums, target);
        System.out.println(target + " is found at index - " + result[0]
            + " & " + " index - " + result[1]
        );
    }

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> mapObject = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = (target - nums[i]);
            if (mapObject.containsKey(complement)) {
                return new int[] {mapObject.get(complement), i};
            } else {
                mapObject.put(nums[i], i);
            }
        }
        throw new IllegalArgumentException("No two sum solution found.");
    }
}
