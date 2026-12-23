package BasicDSA.Coding;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNRC {
    static void main() {
        String input = "a b";
        Character result = firstNonRepeatingChar(input);
        System.out.println(result);
    }

    public static Character firstNonRepeatingChar(String input) {
        // edge case check
        if (input == null || input.isEmpty()) {
            return null;
        }

        Map<Character, Integer> counts = new LinkedHashMap<>();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            counts.put(ch, counts.getOrDefault(ch, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            if (entry.getValue().equals(1)) {
                return entry.getKey();
            }
        }

        return null;
    }
}
