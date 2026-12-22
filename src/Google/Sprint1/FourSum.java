package Google.Sprint1;

import java.util.*;

public class FourSum {

    public static List<List<Integer>> fourSum(int[] nums, int target) {
        int n = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            // skip duplicated i
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            for (int j = (i + 1); j < n; j++) {
                // skip duplicated j
                if (j > (i + 1) && nums[j] == nums[j - 1]) continue;
                int k = j + 1;
                int l = n - 1;
                // 2 - pointer approach starts here
                while (k < l) {
                    // skip duplicated k
                    if (k > (j + 1) && nums[k] == nums[k - 1]) {
                        k++;
                        continue;
                    }
                    long sum = (long) nums[i] + nums[j] + nums[k] + nums[l];
                    if (sum > target) {
                        l--;
                    } else if (sum < target) {
                        k++;
                    } else if (sum == target) {
                        result.add(Arrays.asList(nums[i], nums[j], nums[k], nums[l]));
                        k++;
                        l--;
                    }
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(fourSum(new int[]{1, 0, -1, 0, -2, 2}, 0));
        // expected: [[-2, -1, 1, 2], [-2, 0, 0, 2], [-1, 0, 0, 1]]

        System.out.println(fourSum(new int[]{2, 2, 2, 2, 2}, 8));
        // expected: [[2, 2, 2, 2]]

        System.out.println(fourSum(new int[]{1000000000, 1000000000, 1000000000, 1000000000}, -294967296));
        // expected: []  (prints a wrong quadruplet if sum is int)
    }
}