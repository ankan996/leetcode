package BasicDSA.DSA_Practice;

import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        int[] nums = {100, 4, 200, 1, 3, 2};
        int result = longestConsecutive(nums);
        System.out.println(result);
    }

    public static int longestConsecutive(int[] nums) {

        ExecutorService executorService = Executors.newFixedThreadPool(3);
        // edge case check
        if (nums == null || nums.length == 0) return 0;

        // initialize HashSet
        HashSet<Integer> set = new HashSet<>();
        int maxLength = 0;

        // Step-1: Insert all elements into the hashmap
        for (int num : nums) {
            set.add(num);
        }
        // Step-2: Loop through the set
        for (int num : set) {
            // Step - 3: check if any predecessor of current number exists
            if (!set.contains(num - 1)) {
                // which means: it's the start of the chain
                int current = num;
                int length = 1;

                // Step-4: count the chain
                while (set.contains(current + 1)) {
                    current++;
                    length++;
                }
                // Step-5: track the longest one
                maxLength = Math.max(maxLength, length);
            }
        }
        return maxLength;
    }
}