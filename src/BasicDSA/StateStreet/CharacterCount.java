package BasicDSA.StateStreet;

import java.util.HashMap;
import java.util.Map;

public class CharacterCount {
    public static void main(String[] args) {
        String input = "Java 123";
        Map<Character, Integer> result = charCount(input);
        for (Map.Entry<Character, Integer> entry : result.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }

    public static Map<Character, Integer> charCount(String input) {
        Map<Character, Integer> characterIntegerMap = new HashMap<>();
        // edge case check
        if (input == null || input.isEmpty()) {
            return characterIntegerMap;
        }

        String filteredString =
                input.replaceAll("[^A-Za-z]", "").toLowerCase();


        for (int i = 0; i < filteredString.length(); i++) {
            char ch = filteredString.charAt(i);
            characterIntegerMap.put(ch, characterIntegerMap.getOrDefault(ch, 0) + 1);
        }

        return characterIntegerMap;




    }
}
