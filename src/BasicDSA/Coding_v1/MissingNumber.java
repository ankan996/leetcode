package BasicDSA.Coding_v1;

public class MissingNumber {
    static void main() {
        int[] arr = {0, 2, 3, 1, 4};
        // sum of n natural numbers
        int n = arr.length;
        int expectedSum = n * (n + 1)/2;
        int actualSum = 0;

        for (int i = 0; i < arr.length; i++) {
            actualSum = actualSum + arr[i];
        }
        int missingNumber = expectedSum - actualSum;
        System.out.println(missingNumber);
    }
}
