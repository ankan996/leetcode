package BasicDSA.DSA_Reboot;

public class LeftRotate {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6};
        int rotation = 2;
        rotateArrayLeft(nums, rotation);
        printArray(nums);
        int[] nums1 = {1, 2, 3, 4, 5, 6};
        rotateArrayRight(nums1, rotation);
        printArray(nums1);
    }
    public static void rotateArrayRight(int[] nums, int rotation) {
        // edge cases to check
        if (nums == null || nums.length <= 1) return;
        rotation = rotation % nums.length;
        if (rotation == 0) return;

        reverseArray(nums, 0, nums.length - 1);
        reverseArray(nums, 0, rotation - 1);
        reverseArray(nums, rotation, nums.length - 1);
    }

    public static void rotateArrayLeft(int[] nums, int rotation) {
        // edge cases to check
        if (nums == null || nums.length <= 1) return;
        rotation = rotation % nums.length;
        if (rotation == 0) return;

        reverseArray(nums, 0, rotation - 1);
        reverseArray(nums, rotation, nums.length - 1);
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
        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

}
