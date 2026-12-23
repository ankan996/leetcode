package BasicDSA.DSA.Week1;

public class MissingNumber {
    public static void main(String[] args) {

        int[] nums = {0, 2, 3, 1, 4};
        int n = nums.length;
        int expectedSum = n * (n + 1)/2;
        int actualSum = 0;
        // add all the elements
        for (int num : nums) {
            actualSum = actualSum + num;
        }

        System.out.println(expectedSum - actualSum);
    }
}
