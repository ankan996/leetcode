package BasicDSA.DSA_Practice;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] nums = {0, 0, 3, 3, 5, 6};
        int result = removeDuplicates(nums);
        System.out.println(result);
    }
    public static int removeDuplicates(int[] nums) {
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
