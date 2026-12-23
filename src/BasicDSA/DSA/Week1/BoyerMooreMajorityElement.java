package BasicDSA.DSA.Week1;

public class BoyerMooreMajorityElement {
    public static void main(String[] args) {
        int[] nums = {7, 0, 0, 1, 7, 7, 2, 7, 7};
        int result = majorityElement(nums);
        System.out.println(result);
    }
    public static int majorityElement(int[] nums) {
        int candidate = 0;
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            if (count == 0) {
                candidate = nums[i];
            }
            if (nums[i] == candidate) {
                count++;
            } else count--;
        }
        return candidate;
    }
}
