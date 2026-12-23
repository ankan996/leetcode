package BasicDSA.DSA_Practice;
import java.util.HashSet;

public class LongestConsecutiveSequence1 {
    public static void main(String[] args) {
        int[] nums = {100, 4, 200, 1, 3, 2};
        int result = longestConsecutive(nums);
        System.out.println(result);
    }

    public static int longestConsecutive(int[] nums) {
        // edge case check
        if (nums == null || nums.length == 0) return 0;

        // declaration and initializations
        HashSet<Integer> set = new HashSet<>();
        int maxLength = 0;


        // Step-1: Insert all elements inside the set
        for (int num : nums) {
            set.add(num);
        }

        // Step-2: Loop through the set and figure out if there is any predecessor of the current element
        for (int num : set) {
            if (!(set.contains(num - 1))) {
                // if the above condition satisfies: means we got the current element
                int currentElement = num;
                // we will assign 1 as length
                int length = 1;

                // Step-3: check if we get consecutive elements from the current element & count
                while (set.contains(currentElement + 1)) {
                    currentElement++;
                    length++;
                }

                //  Step-4: track the longest one
                maxLength = Math.max(maxLength, length);
            }
        }
        return maxLength;
    }
}