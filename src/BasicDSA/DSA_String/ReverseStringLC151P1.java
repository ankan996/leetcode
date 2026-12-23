package BasicDSA.DSA_String;

public class ReverseStringLC151P1 {
    public static void main(String[] args) {
        String s = "the sky is blue";

        // convert to a char array
        char[] str = s.toCharArray();

        // step 1: reverse the entire string
        reverse(str, 0, str.length - 1);
        // step 2: reverse each words
        reverseWords(str);
        // step 3: clean up spaces
        String res = cleanSpace(str);
        System.out.println(res);
    }

    public static void reverse(char[] str, int start, int end) {
        while (start < end) {
            char temp = str[start];
            str[start] = str[end];
            str[end] = temp;
            start++;
            end--;
        }
    }
    public static void reverseWords(char[] str) {
        // 2-pointer approach
        int left = 0;
        int right = 0;
        while (left < str.length) {
            // drive the left pointer
            while (left < str.length && str[left] == ' ') left++;
            // transfer the index back to right
            right = left;
            // drive the right pointer
            while (right < str.length && str[right] != ' ') right++;
            // call reverse method: start = left & end = right - 1
            reverse(str, left, right - 1);
            left = right;
        }
    }
    public static String cleanSpace(char[] str) {
        // 2-pointer approach
        int left = 0;
        int right = 0;
        while (right < str.length) {
            while (right < str.length && str[right] == ' ') right++;
            while (right < str.length && str[right] != ' ') {
                str[left] = str[right];
                left++;
                right++;
            }
            while (right < str.length && str[right] == ' ') right++;
            if (right < str.length) {
                str[left] = ' ';
                left++;
            }
        }
        return new String(str).substring(0, left);
    }
}
