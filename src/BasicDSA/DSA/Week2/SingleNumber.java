package BasicDSA.DSA.Week2;

public class SingleNumber {
    public static void main(String[] args) {
        int[] nums = {2, 2, 2, 3};
        int result = singleNumber(nums);
        System.out.println(result);
    }

    public static int singleNumber(int[] nums) {
        // edge case check
        if (nums == null || nums.length == 0) return -1;
        int result = 0;
        for (int i = 0; i < nums.length; i++) {
            result = result ^ nums[i];
        }

        return result;
    }


}
