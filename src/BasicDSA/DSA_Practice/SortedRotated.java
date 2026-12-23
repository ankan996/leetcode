package BasicDSA.DSA_Practice;

public class SortedRotated {
    public static void main(String[] args) {
        int[] nums = {3,4,5,1,2};
        boolean result = check(nums);
        System.out.println(result);
    }

    public static boolean check(int[] nums) {
        // edge case
        if (nums == null || nums.length < 2) {
            return false;
        }
        int drops = 0;
        int length = nums.length;
        for (int i = 0; i < length; i++) {
            // logic starts
            // I will count the drops here
            if (nums[i] > nums[(i+1) % length]) {
                drops++;
            }
            if (drops > 1) return false;
        }
        return true;
    }
}
