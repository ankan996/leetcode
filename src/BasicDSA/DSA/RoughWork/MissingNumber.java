package BasicDSA.DSA.RoughWork;

public class MissingNumber {
    static void main() {
        int[] nums = {0, 2, 3, 1, 4};
        // sum of first n natural numbers: n * (n + 1)/2
        int n = nums.length;
        int expectedSum = n * (n + 1)/2;
        System.out.println(expectedSum);

        // find the actual sum
        int actualSum = 0;
        for (int num : nums) {
            actualSum = actualSum + num;
        }

        System.out.println(expectedSum - actualSum);


    }
}
