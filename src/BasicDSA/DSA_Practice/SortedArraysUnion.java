package BasicDSA.DSA_Practice;

import java.util.Arrays;

public class SortedArraysUnion {
    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 4, 5};
        int[] nums2 = {1, 2, 7};

        int[] result = unionArray(nums1, nums2);
        System.out.println(Arrays.toString(result));
    }

    public static int[] unionArray(int[] nums1, int[] nums2) {
    // declare a temp array to store the results: will trim at the end.
        int[] temp = new int[nums1.length + nums2.length];

        int i = 0, j = 0;
        int indexPointer = 0;

        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] < nums2[j]) {
                if (indexPointer == 0 || temp[indexPointer - 1] != nums1[i]) {
                    // use the approach of use first and increment later for variable: indexPointer
                    temp[indexPointer++] = nums1[i];
                }
                i++;
            } else if (nums1[i] > nums2[j]) {
                if (indexPointer == 0 || temp[indexPointer - 1] != nums2[j]) {
                    // use same approach: use first and increment later
                    temp[indexPointer++] = nums2[j];
                }
                j++;
            } else if (nums1[i] == nums2[j]) {
                if (indexPointer == 0 || temp[indexPointer - 1] != nums1[i]) {
                    // same approach: use first and increment later
                    temp[indexPointer++] = nums1[i];
                }
                // incrementing both the counters: to skip duplicate entries in temp array
                i++;
                j++;
            }
        }

        // code to insert remaining elements from nums1 array
        while (i < nums1.length) {
            // check first: do not allow duplicate elements to get inside the result array
            if (indexPointer == 0 || temp[indexPointer - 1] != nums1[i]) {
                // approach: use the current value of indexPointer and then increment
                temp[indexPointer++] = nums1[i];
            }
            i++;
        }

        // code to insert remaining elements from nums2 array
        while (j < nums2.length) {
            // check first: do not allow duplicate elements inside the result array
            if (indexPointer == 0 || temp[indexPointer - 1] != nums2[j]) {
                // approach: use the current value of indexPointer and then increment
                temp[indexPointer++] = nums2[j];
            }
            j++;
        }

        // trim the result array
        return Arrays.copyOf(temp, indexPointer);
    }
}