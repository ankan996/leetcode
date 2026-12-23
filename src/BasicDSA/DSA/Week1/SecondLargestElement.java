package BasicDSA.DSA.Week1;

public class SecondLargestElement {
    public static void main(String[] args) {
        int[] nums = new int[]{3,2,1};
        SecondLargestElement sle = new SecondLargestElement();
        int res = sle.SLE(nums);
        System.out.println(res);

    }

    public int SLE(int[] nums) {

        // edge case check
        if (nums == null || nums.length < 2) return -1;

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            // current element can be > assumed largest
            if (nums[i] > largest) {
                secondLargest = largest;
                largest = nums[i];
            } else
                // (current element < assumed largest) && (current element > assumed secondLargest)
                if (nums[i] < largest && nums[i] > secondLargest) {
                    secondLargest = nums[i];
                }

        }
        if (secondLargest == Integer.MIN_VALUE) return -1;
        return secondLargest;
    }
}
