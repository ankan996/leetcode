package BasicDSA.StateStreet;

public class ReverseArray {
    public static void main(String[] args) {
        int[] arr = {2, 11, 5, 10, 7, 8};
        reverseArray(arr);
        printArray(arr);
    }

    public static void printArray(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) {
                sb.append(", ");
            }
        }
        System.out.println(sb);
    }

    public static void reverseArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}
