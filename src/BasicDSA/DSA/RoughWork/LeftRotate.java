package BasicDSA.DSA.RoughWork;

import java.util.Arrays;

public class LeftRotate {
    public static void main(String[] args) {
     int[] nums = {1, 2, 3, 4, 5, 6};
     int k = 2;
     rotateArray(nums, k);
     printArray(nums);
    }

    public static void rotateArray(int[] nums, int k) {
        // edge case check
        if (nums == null || nums.length == 0) return;
        k = k % nums.length;
        if (k == 0) return;

        reverseArray(nums, 0, k - 1);
        reverseArray(nums, k, nums.length - 1);
        reverseArray(nums, 0, nums.length - 1);
    }

    public static void reverseArray(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

    public static void printArray(int[] nums) {
            System.out.print(Arrays.toString(nums));
    }
}
