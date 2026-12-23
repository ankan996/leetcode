package BasicDSA.DSA.Week1;

public class MoveZeroes {
    public static void main(String[] args) {
        int[] nums = {0, 1, 4, 0, 5, 2};
        moveZeroes(nums);
        printArray(nums);
    }

    public static void moveZeroes(int[] nums) {
        if (nums == null || nums.length <= 1) return;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] != 0) {
                nums[left] = nums[right];
                left++;
            }

        }

        // place all the vacant indices with 0
        for (int i = left; i < nums.length; i++) {
            nums[i] = 0;

        }
    }

    public static void printArray(int[] nums) {
        for (int num : nums) {
            System.out.print(num + " ");
        }
    }
}
