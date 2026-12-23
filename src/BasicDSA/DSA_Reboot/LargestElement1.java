package BasicDSA.DSA_Reboot;

public class LargestElement1 {
    public static void main(String[] args) {
        int[] nums = {3,3,6,1};
        int res = largestElement1(nums);
        System.out.println(res);
    }

    public static int largestElement1(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Array is empty.");
        }
        int largestNumber = Integer.MIN_VALUE;
        for (int num : nums) {
            if (num > largestNumber) {
                largestNumber = num;
            }
        }
        return largestNumber;
    }
}
