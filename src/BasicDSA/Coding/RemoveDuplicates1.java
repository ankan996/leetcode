package BasicDSA.Coding;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicates1 {
    static void main() {
        String input = "Programming";
        String res = removeDuplicates1(input);
        System.out.println(res);

    }

    public static String removeDuplicates1(String input) {
        // edge case check
        if (input == null || input.isEmpty()) {
            return "";
        }

        String cleaned = input.replaceAll("[^A-Za-z]", "").trim();

        Set<Character> seen = new HashSet<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < cleaned.length(); i++) {
            char ch = Character.toLowerCase(cleaned.charAt(i));
            if (!(seen.contains(ch))) {
                seen.add(ch);
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}
