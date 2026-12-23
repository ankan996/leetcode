package BasicDSA.DSA_Reboot;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RemoveDuplicatesSortedArray {
    public static void main(String[] args) {
    int[] nums = {0, 0, 3, 3, 5, 6};
    int[] res = removeDuplicates(nums);
        System.out.println(Arrays.toString(res));
    }

    public static int[] removeDuplicates(int[] nums) {
        int left = 0;
        for (int right = 1; right < nums.length; right++) {
            if (nums[right] != nums[left]) {
                left++;
                nums[left] = nums[right];
            }
        }
       int[] res = new int[left + 1];
        for (int i = 0; i <= left; i++) {
            res[i] = nums[i];
        }
        return res;
    }
}
