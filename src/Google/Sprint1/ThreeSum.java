package Google.Sprint1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    public static void main(String[] args) {
        int[] nums = {-1, 0, 1, 2, -1, -4};

        ThreeSum solution = new ThreeSum();
        System.out.println("Output: " + solution.threeSum(nums));
    }

    private List<List<Integer>> threeSum(int[] nums) {
        // find the length of the array
        int n = nums.length;
        List<List<Integer>> result = new ArrayList<>();
        // sort the array in ascending order
        Arrays.sort(nums);
        for (int i = 0; i < n; i++) {
            // skip repeated i
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            // 2-pointer approach starts here
            int j = i + 1;
            int k = n - 1;
            while (j < k) {
                // skip repeated j
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    j++;
                    continue;
                }
                int sum = nums[i] + nums[j] + nums[k];
                if (sum < 0) {
                    j++;
                } else if (sum > 0) {
                    k--;
                } else if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    j++;
                    k--;
                }
            }
        }
        return result;
    }
}
