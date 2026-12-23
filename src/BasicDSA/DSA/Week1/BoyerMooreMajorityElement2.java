package BasicDSA.DSA.Week1;

import java.util.ArrayList;
import java.util.List;

public class BoyerMooreMajorityElement2 {
    public static void main(String[] args) {

        int[] nums = {1, 2, 1, 1, 3, 2, 2};
        List<Integer> result = majorityElementTwo(nums);
        System.out.println(result);
    }

    public static List<Integer> majorityElementTwo(int[] nums) {
        int candidate1 = 0, candidate2 = 0;
        int count1 = 0, count2 = 0;


        // step-1
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == candidate1) {
                count1++;
            } else if (nums[i] == candidate2) {
                count2++;
            } else if (count1 == 0) {
                candidate1 = nums[i];
                count1 = 1;
            } else if (count2 == 0) {
                candidate2 = nums[i];
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        // step-2

        // reset counts
        count1 = 0;
        count2 = 0;
        // count actual occurrences
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == candidate1) {
                count1++;
            } else if (nums[i] == candidate2) {
                count2++;
            }
        }
        // collect results
        List<Integer> result = new ArrayList<>();
        if (count1 > nums.length/3) result.add(candidate1);
        if (count2 > nums.length/3) result.add(candidate2);

        return result;

    }
}
