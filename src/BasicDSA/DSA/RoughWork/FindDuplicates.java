package BasicDSA.DSA.RoughWork;

import java.util.List;
import java.util.ArrayList;

public class FindDuplicates {
    static void main() {
        int[] arr = {4,3,2,7,8,2,3,1};
        List<Integer> result = findDuplicates(arr);
        System.out.println(result);
    }

    public static List<Integer> findDuplicates(int[] nums) {
        List<Integer> result = new ArrayList<>();
        // edge case check
        if (nums == null || nums.length == 0) {
            return List.of();
        }

        for (int i = 0; i < nums.length; i++) {
            int index = Math.abs(nums[i]);
            if (nums[index - 1] < 0) {
                // add to the list
                result.add(index);
            } else {
                // multiply with (-1)
                nums[index - 1] = -1 * nums[index - 1];
            }
        }

        return result;
    }
}
