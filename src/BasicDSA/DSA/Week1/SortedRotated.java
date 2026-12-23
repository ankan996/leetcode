package BasicDSA.DSA.Week1;

public class SortedRotated {
    public static void main(String[] args) {
        int[] nums = new int[] {3,4,5,1,2};
        boolean result = check(nums);
        System.out.println(result);
    }
    public static boolean check(int[] nums) {
        // edge case
        if (nums == null || nums.length < 2) return false;
        int n = nums.length;
        int drops = 0;

        for (int i = 0; i < n; i++) {
            // logic
            if (nums[i] > nums[(i + 1) % n]) {
                drops++;
            }
            // check the count of drops now and early exit if count exceeds 1
            if (drops > 1) return false;
        }

        return true;
    }
}
