package BasicDSA.DSA.Week3;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        int[] nums = {100, 4, 200, 1, 3, 2};
        int result = longestConsecutive(nums);
        System.out.println(result);
    }

    public static int longestConsecutive(int[] nums) {

        // edge case check
        if (nums == null || nums.length == 0) return 0;

        // initialize HashSet
        Set<Integer> set = new HashSet<>();

        int maxLength = 0;

        // insert all the elements inside the set: to achieve -> O(n)
        for (int num : nums) {
            set.add(num);
        }

        // loop through the set to check if any predecessor exists for the current element
         for (int num : set) {
             if (!set.contains(num - 1)) {
                 // we found the root element
                 int rootElement = num;
                 int length = 1;

                 // count the chain
                 while (set.contains(rootElement + 1)) {
                     rootElement++;
                     length++;
                 }

                 // calculate the maxLength
                 maxLength = Math.max(maxLength, length);
             }
         }

         // return the maxLength
        return maxLength;
    }
}
