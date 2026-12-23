package BasicDSA.Coding;

import java.util.HashMap;
import java.util.Map;

public class CharacterCount {
    static void main() {
        String input = "Java 123";
        Map<Character, Integer> result = charCount(input);
        for (Map.Entry<Character, Integer> entry : result.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }

    public static Map<Character, Integer> charCount(String inputStr) {
        Map<Character, Integer> characterIntegerMap = new HashMap<>();
        // edge case check
        if (inputStr == null || inputStr.isBlank()) {
            return characterIntegerMap;
        }

        String filteredString = inputStr.replaceAll("[^A-Za-z]", "").toLowerCase();

        for (int i = 0; i < filteredString.length(); i++) {
            // pick one character at a time
            char ch = filteredString.charAt(i);
            characterIntegerMap.put(ch, characterIntegerMap.getOrDefault(ch, 0) + 1);
        }

        return characterIntegerMap;
    }

}
