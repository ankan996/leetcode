package BasicDSA.DSA.Week1;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] nums = {0, 0, 3, 3, 5, 6};
        int k = removeDuplicates(nums);
        //System.out.println(k);
        for (int i = 0; i < k; i++) {
            System.out.print(nums[i] + " ");

        }    }

    public static int removeDuplicates(int[] nums) {
        // two-pointer approach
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
