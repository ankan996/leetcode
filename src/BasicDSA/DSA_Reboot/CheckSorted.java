package BasicDSA.DSA_Reboot;
// Increasing Order
public class CheckSorted {
    public static void main(String[] args) {
        int[] nums = {5,4,6,7,8};
        int n = nums.length;
        boolean res = arraySortedOrNot(nums, n);
        System.out.println(res);
    }

    public static boolean arraySortedOrNot(int[] arr, int n) {
        // edge case: if the array is empty or only 1 element. Meaning, array is trivially sorted
        if (arr == null || arr.length == 1) return true;

        for (int i = 1; i < n; i++) {
            // Violating rule: check if the current element is smaller than the previous element
            // if yes, break: return false else continue
            if (arr[i] < arr[i-1]) {
                return false;
            }
        }
        return true;
    }
}
