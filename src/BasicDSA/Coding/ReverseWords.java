package BasicDSA.Coding;

import java.util.Arrays;

public class ReverseWords {
    static void main() {
        String input = "the sky is blue";
        String result = reverseWords(input);
        System.out.println(result);

    }

    public static String reverseWords(String input) {
        // edge case check
        if (input == null || input.isEmpty()) {
            return "";
        }

        String[] words = input.trim().split("\\s+");
        System.out.println(Arrays.toString(words));
        StringBuilder sb = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            if (words[i].matches("[A-Za-z]+")) {
                sb.append(words[i]);
                if (i > 0) {
                    sb.append(" ");
                }
            }

        }
        return sb.toString();
    }
}
