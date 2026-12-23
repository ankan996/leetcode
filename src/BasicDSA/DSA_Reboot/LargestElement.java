package BasicDSA.DSA_Reboot;

public class LargestElement {
    public static void main(String[] args) {
        int[] nums = {3,3,6,1};
        int res = largestElement(nums);
        System.out.println(res);
    }

    public static int largestElement(int[] nums) {
        // edge case check
        if (nums == null || nums.length == 0) return 0;
        int largestNumber = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > largestNumber) {
                largestNumber = nums[i];
            }
        }
        return largestNumber;
    }
}
