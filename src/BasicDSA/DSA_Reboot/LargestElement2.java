package BasicDSA.DSA_Reboot;

public class LargestElement2 {
    public static void main(String[] args) {
        int[] nums = {3,3,6,1};
        int result = largestElement(nums);
        System.out.println(result);
    }

    public static int largestElement(int[] nums) {
        // edge case check
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Invalid input !!!");
        }

        int largestElement = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (largestElement < nums[i]) {
                largestElement = nums[i];
            }
        }
        return largestElement;

    }
}
