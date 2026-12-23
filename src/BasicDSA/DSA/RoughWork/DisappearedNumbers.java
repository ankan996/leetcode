package BasicDSA.DSA.RoughWork;

import java.util.ArrayList;
import java.util.List;

public class DisappearedNumbers {
    static void main() {
        int[] nums = {4,3,2,7,8,2,3,1};
        List<Integer> result = findDisappearedNumbers(nums);
        System.out.println(result);
    }

    public static List<Integer> findDisappearedNumbers(int[] nums) {
        // edge case check
        if (nums == null || nums.length == 0) {
            return List.of();
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int index = Math.abs(nums[i]);

            if (nums[index - 1] > 0) {
                nums[index - 1] = -1 * nums[index - 1];
            }
        }

        for (int i = 0; i < nums.length; i++) {
            // check if any number is still positive
            if (nums[i] > 0) {
                result.add(i + 1);
            }
        }

        return result;


    }

}
