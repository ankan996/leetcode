package BasicDSA.Coding_v1;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {
    static void main() {
        // Declare an array
        int[] nums = {1,2,3,4,4};
        System.out.println(checkDuplicates(nums));
    }

    public static boolean checkDuplicates(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
          if (set.contains(num)) {
               return true;
          } else {
              set.add(num);
          }
        }
        return false;
    }
}
