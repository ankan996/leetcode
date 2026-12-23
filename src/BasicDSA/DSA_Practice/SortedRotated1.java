package BasicDSA.DSA_Practice;

public class SortedRotated1 {
    public static void main(String[] args) {
        int[] nums = {1,2,3};
        boolean result = check(nums);
        System.out.println(result);

    }

    public static boolean check(int[] nums) {
        // edge case
        if (nums == null || nums.length < 2) return false;
        int length = nums.length;
        int drops = 0;

        for (int i = 0; i < length; i++) {

            // wrap around logic to check last element with first element
            if (nums[i] > nums[(i + 1) % length]) {
                drops++;
            }
            if (drops > 1) return false;
        }

        return true;
    }
}
