package BasicDSA.DSA.Week1;

public class RearrangeBySign {
    public static void main(String[] args) {

    }

    public static int[] rearrangeBySign(int[] nums) {
        // edge case
        if (nums == null || nums.length == 0) return nums;
        // create a result array
        int[] result = new int[nums.length];

        int posIndex = 0;
        int negIndex = 1;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) {
                result[posIndex] = nums[i];
                posIndex = posIndex + 2;
            } else {
                result[negIndex] = nums[i];
                negIndex = negIndex + 2;
            }
        }

        return result;

    }
}
