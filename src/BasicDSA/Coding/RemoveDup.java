package BasicDSA.Coding;

public class RemoveDup {
    static void main() {
        int[] nums = {0, 0, 3, 3, 5, 6};
        System.out.println(removeDup(nums));
    }

    public static int removeDup(int[] nums) {
        // edge case check

        if (nums == null || nums.length == 0) return -1;

        int left = 0;
        for (int right = 1; right < nums.length; right++) {
            if (nums[right] != nums[left]) {
                left++;
                nums[left] = nums[right];
            }
        }

        return left + 1;
    }
}
