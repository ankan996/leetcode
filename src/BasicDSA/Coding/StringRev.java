package BasicDSA.Coding;

public class StringRev {
    static void main() {
        String input = "Hello";
        String result = reverseString(input);
        System.out.println(result);
    }

    public static String reverseString(String inputStr) {
        if (inputStr == null || inputStr.isBlank()) {
            return "Invalid Input !!!";
        }

        // Convert the input String to a char array
        char[] chars = inputStr.toCharArray();

        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }

        return new String(chars);
    }
}
