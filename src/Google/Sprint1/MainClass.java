package Google.Sprint1;

public class MainClass {
    public static void main(String[] args) {
        int[] a = {6, 5, 3, 8, 1};
        mergeSort(a, 0, a.length - 1);
        for (int e : a) {
            System.out.print(e + " ");
        }
    }

    static void mergeSort(int[] a, int low, int high) {
        if (low >= high) return;            // base case: 0 or 1 element
        int mid = low + (high - low) / 2;   // avoids int overflow
        mergeSort(a, low, mid);
        mergeSort(a, mid + 1, high);
        merge(a, low, mid, high);
    }

    static void merge(int[] nums, int low, int mid, int high) {
        int n1 = (mid - low) + 1;
        int n2 = (high - mid);
        int[] left = new int[n1];
        int[] right = new int[n2];

        // copy the left half
        for (int i = 0; i < n1; i++) {
            left[i] = nums[low + i];
        }

        // copy the right half
        for (int j = 0; j < n2; j++) {
            right[j] = nums[(mid + 1) + j];
        }

        int i = 0;      // reads from left
        int j = 0;      // reads from right
        int k = low;    // writes into nums

        // take the smaller front element
        while ((i < n1) && (j < n2)) {
            if (left[i] <= right[j]) {
                nums[k] = left[i];
                i++;
            } else {
                nums[k] = right[j];
                j++;
            }
            k++;
        }

        // copy leftovers from left
        while (i < n1) {
            nums[k] = left[i];
            i++;
            k++;
        }

        // copy leftovers from right
        while (j < n2) {
            nums[k] = right[j];
            j++;
            k++;
        }
    }
}