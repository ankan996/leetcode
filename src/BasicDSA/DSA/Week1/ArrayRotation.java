package BasicDSA.DSA.Week1;

public class ArrayRotation {
    public static void main(String[] args) {
        int k = 3;

        int[] nums1 = {1, 2, 3, 4, 5, 6, 7};
        System.out.println("Rotating " + k + " times to the right.");
        rotateArrayRightByOne(nums1, k);
        printArray(nums1);
        System.out.println();

        int[] nums2 = {1, 2, 3, 4, 5, 6, 7};
        System.out.println("Rotating " + k + " times to the left.");
        rotateArrayLeftByOne(nums2, k);
        printArray(nums2);

    }

    public static void rotateArrayRightByOne(int[] nums, int k) {

        if (nums == null || nums.length <= 1) return;

        k = k % nums.length;
        if (k == 0) return;

        reverseArray(nums, 0, (nums.length - 1));
        reverseArray(nums, 0, (k - 1));
        reverseArray(nums, k, (nums.length - 1));

    }

    public static void rotateArrayLeftByOne(int[] nums, int k) {

        if (nums == null || nums.length <= 1) return;

        k = k % nums.length;
        if (k == 0) return;

        reverseArray(nums, 0, (k - 1));
        reverseArray(nums, k, (nums.length - 1));
        reverseArray(nums, 0, (nums.length - 1));

    }

    public static void reverseArray(int[] nums, int start, int end) {
        if (nums == null || nums.length <= 1) return;
        if (start < 0 || end >= nums.length) return;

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
    }
}
