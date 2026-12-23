package BasicDSA.Coding;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicates {
    static void main() {
        String input = "programming";
        String result = removeDuplicates(input);
        System.out.println(result);
    }

    public static String removeDuplicates(String input) {
        // edge case check
        if (input == null || input.isEmpty()) {
            return "";
        }

        Set<Character> seen = new HashSet<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (!seen.contains(ch)) {
                seen.add(ch);
                sb.append(ch);
            }
        }

        return sb.toString();

    }
}