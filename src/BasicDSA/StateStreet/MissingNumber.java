package BasicDSA.StateStreet;

public class MissingNumber {
    public static void main(String[] args) {
        int[] nums = new int[] {0, 1, 2, 4, 5, 6};
        int result = missingNumber(nums);
        System.out.println(result);
    }

    public static int missingNumber(int[] nums) {
        int n = nums.length;
        int expectedSum = n * (n + 1)/2;
        int actualSum = 0;

        for (int num : nums) {
            actualSum = actualSum + num;
        }

        return expectedSum - actualSum;
    }
}

