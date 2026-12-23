package BasicDSA.StateStreet;

public class ArrayRotate {
    public static void main(String[] args) {
        int[] numsRight = {1,2,3,4,5,6};
        int rotateRight = 2;

        System.out.println("Rotating the array to the right by " + 2 + " times.");
        rotateRight(numsRight, rotateRight);
        printArray(numsRight);

        int[] numsLeft = {1,2,3,4,5,6};
        int rotateLeft = 2;

        System.out.println("Rotating the array to the left by " + 2 + " times.");
        rotateLeft(numsLeft, rotateLeft);
        printArray(numsLeft);
    }

    public static void rotateRight(int[] nums, int rotation) {
        rotation = rotation % nums.length;
        reverseArray(nums, 0, nums.length - 1);
        reverseArray(nums, 0, rotation - 1);
        reverseArray(nums, rotation, nums.length - 1);
    }
    public static void rotateLeft(int[] nums, int rotation) {
        rotation = rotation % nums.length;

        reverseArray(nums, 0, rotation - 1);
        reverseArray(nums, rotation, nums.length - 1);
        reverseArray(nums, 0, nums.length - 1);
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
        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
