package BasicDSA.DSA.Week1;

public class MaxConsecutiveOne {
    public static void main(String[] args) {
        int[] nums = {1, 1, 0, 0, 1, 1, 1, 0};
        int res = findMaxConsecutiveOnes(nums);
        System.out.println(res);
    }

    public static int findMaxConsecutiveOnes(int[] nums) {
        // edge case
        if (nums == null || nums.length == 0) return -1;

        int currentCount = 0;
        int maxCount = 0;

        for (int num : nums) {
            if (num == 1) {
                currentCount++;
                maxCount = Math.max(currentCount, maxCount);
            } else currentCount = 0;
        }
        return maxCount;
    }
}
