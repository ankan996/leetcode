package BasicDSA.DSA.Week2;

import java.util.HashSet;

public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        int[] nums = {100, 4, 200, 1, 3, 2};
        int result = longestConsecutive(nums);
        System.out.println(result);

    }

    public static int longestConsecutive(int[] nums) {
        // edge case
        if (nums == null || nums.length == 0) return 0;

        // initialize HashSet
        HashSet<Integer> set = new HashSet<>();

        int maxLength = 0;

        // Step - 1: put all the elements in HashSet
        for (int num : nums) {
            set.add(num);
        }


        // Step - 2: loop through the set
        for (int num : set) {
            // Step - 3: check if any predecessor of current number exists
            if (!set.contains(num - 1)) {
                // which means: it's the start of a chain
                int current = num;
                int length = 1;

                // Step 4: count the chain
                while (set.contains(current + 1)) {
                    current++;
                    length++;
                }

                // Step 5: track the longest
                maxLength = Math.max(maxLength, length);
            }
        }
        return maxLength;
    }
}