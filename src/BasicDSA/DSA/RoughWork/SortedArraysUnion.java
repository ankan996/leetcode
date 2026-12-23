package BasicDSA.DSA.RoughWork;

import java.util.Arrays;

public class SortedArraysUnion {
    static void main() {
        int[] nums1 = {1, 2, 3, 4, 5};
        int[] nums2 = {1, 2, 7};
        int[] result = unionArray(nums1, nums2);
        System.out.println(Arrays.toString(result));
    }

    public static int[] unionArray(int[] nums1, int[] nums2) {
        int[] result = new int[nums1.length + nums2.length];

        int i = 0, j = 0;
        int indexPointer = 0;

        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] < nums2[j]) {
                if (indexPointer == 0 || result[indexPointer - 1] != nums1[i]) {
                    // approach: assign the value first then increment the pointer to the next
                    result[indexPointer++] = nums1[i];
                }
                i++;
            } else if (nums1[i] > nums2[j]) {
                if (indexPointer == 0 || result[indexPointer - 1] != nums2[j]) {
                    // approach: assign the value first then increment the pointer to the next
                    result[indexPointer++] = nums2[j];
                }
                j++;
            } else if (nums1[i] == nums2[j]) {
                if (indexPointer == 0 || result[indexPointer - 1] != nums1[j]) {
                    // approach: assign the value first then increment the pointer to the next
                    result[indexPointer++] = nums1[j];
                }
                i++;
                j++;
            }
        }


        // code to insert remaining elements in our result array
        while (i < nums1.length) {
            if (indexPointer == 0 || result[indexPointer - 1] != nums1[i]) {
                // approach: assign the value first then increment the pointer to the next
                result[indexPointer++] = nums1[i];
            }
            i++;
        }

        while (j < nums2.length) {
            if (indexPointer == 0 || result[indexPointer - 1] != nums2[j]) {
                // approach: assign the value first then increment the pointer to the next
                result[indexPointer++] = nums2[j];
            }
            j++;
        }

        return Arrays.copyOf(result, indexPointer);
    }
}
