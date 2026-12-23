package BasicDSA.Coding_v1;

public class ReverseChars {
    static void main() {
        char[] s = {'h','e','l','l','o'};
        reverseString(s);
        printArray(s);
    }

    public static void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;

        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }
    }

    public static void printArray(char[] s) {
        for (char i : s) {
            System.out.print(i + " ");
        }
    }
}