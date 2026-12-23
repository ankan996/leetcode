package BasicDSA.Coding_v1;

import java.util.HashMap;
import java.util.Map;

public class CharacterCount {
    static void main() {
        String input = "Java 123";
        //System.out.println(charCount(input));
        Map<Character, Integer> result = charCount(input);
        for (Map.Entry<Character, Integer> entry : result.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    public static Map<Character, Integer> charCount(String input) {
        Map<Character, Integer> characterIntegerMap = new HashMap<>();
        // edge case check
        if (input == null || input.isBlank()) {
            return characterIntegerMap;
        }
        String filteredString = input.replaceAll("[^A-Za-z]", "").toLowerCase();
        for (int i = 0; i < filteredString.length(); i++) {
            // pick one character from the input string
            char ch = input.charAt(i);
            // place each character inside the map
            characterIntegerMap.put(ch, characterIntegerMap.getOrDefault(ch, 0) + 1);
        }

        return characterIntegerMap;

    }
}
