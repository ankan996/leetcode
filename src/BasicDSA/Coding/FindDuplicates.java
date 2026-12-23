package BasicDSA.Coding;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FindDuplicates {
    static void main() {
        List<Character> duplicateChars = getDuplicateChars("Ankan");
        System.out.println(duplicateChars);
    }

    public static List<Character> getDuplicateChars(String input) {
        // edge case check
        if (input == null || input.isEmpty()) {
            return new ArrayList<>();
        }

        Map<Character, Integer> counts = new LinkedHashMap<>();

        for (int i = 0; i < input.length(); i++) {
            char ch = Character.toLowerCase(input.charAt(i));
            counts.put(ch, counts.getOrDefault(ch, 0) + 1);
        }

        List<Character> duplicates = new ArrayList<>();

        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > 1) {
                duplicates.add(entry.getKey());
            }
        }
        return duplicates;
    }
}
