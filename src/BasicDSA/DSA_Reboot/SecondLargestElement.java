package BasicDSA.DSA_Reboot;

public class SecondLargestElement {
    public static void main(String[] args) {
        int[] nums = new int[] {5, 5, 3};
        int result = SLE(nums);
        System.out.println(result);
    }
    public static int SLE(int[] nums) {
        // edge case check
        if (nums == null || nums.length <2) return -1;

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : nums) {
            // if the current element is > assumed largest
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else
                // current element < largest && > second largest
                if (num < largest && num > secondLargest) {
                    secondLargest = num;
                }
        }
        if (secondLargest == Integer.MIN_VALUE) return -1;
        return secondLargest;
    }
}
