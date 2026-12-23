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
        int n1 = mid - low + 1;
        int n2 = high - mid;
        int[] left = new int[n1];
        int[] right = new int[n2];

        for (int i = 0; i < n1; i++) left[i] = nums[low + i];
        for (int j = 0; j < n2; j++) right[j] = nums[mid + 1 + j];

        int i = 0, j = 0, k = low;
        while (i < n1 && j < n2) {
            if (left[i] <= right[j]) {      // <= keeps it stable
                nums[k++] = left[i++];
            } else {
                nums[k++] = right[j++];
            }
        }
        while (i < n1) nums[k++] = left[i++];
        while (j < n2) nums[k++] = right[j++];
    }
}