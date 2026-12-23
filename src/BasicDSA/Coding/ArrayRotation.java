package BasicDSA.Coding;

public class ArrayRotation {
    static void main() {
        int[] nums = {1,2,3,4,5,6,7};
        int rotation = 4;
        //rotateLeft(nums, rotation);
        rotateRight(nums, rotation);
        printArray(nums);
    }

    public static void rotateLeft(int[] nums, int rotation) {
        int arrayLength = nums.length;
        rotation = rotation % arrayLength;

        reverseArray(nums, 0, (rotation - 1));
        reverseArray(nums, rotation, (arrayLength - 1));
        reverseArray(nums, 0, (arrayLength - 1));
    }

    public static void rotateRight(int[] nums, int rotation) {
        int arrayLength = nums.length;
        rotation = rotation % arrayLength;

        reverseArray(nums, 0, (arrayLength - 1));
        reverseArray(nums, 0, (rotation - 1));
        reverseArray(nums, rotation, (arrayLength - 1));
    }

    public static void reverseArray(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

    public static void printArray(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }
}
