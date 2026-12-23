package BasicDSA.DSA_Reboot;

public class MissingNumber {
    public static void main(String[] args) {
        int[] nums = {0, 2, 3, 1, 4};
        int n = nums.length;
        // sum of n natural numbers
        int expectedSum = n * (n + 1)/2;
        int actualSum = 0;
        for (int i = 0; i < n; i++) {
            actualSum = actualSum + nums[i];
        }
        int missingNumber = (expectedSum - actualSum);
        System.out.println(missingNumber);
    }
}
