package BasicDSA.Coding;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {
    static void main() {
        // Declare an array
        int[] nums = {1,2,3,4,4};
        System.out.println(checkDuplicates(nums));
    }

    public static boolean checkDuplicates(int[] nums) {
        Set<Integer> obj = new HashSet<>();
        for (int num : nums) {
            if (obj.contains(num)) {
                return true;
            } else obj.add(num);
        }
       return false;
    }
}
