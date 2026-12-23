package BasicDSA.Coding;

import java.util.HashMap;
import java.util.Map;

public class VowelConsonant1 {
    static void main() {
        Map<String, Integer> result = count("Hello World 123");
        System.out.println(
                "Vowels = " + result.get("vowels") +
                        ", Consonants = " + result.get("consonants")
        );
    }

    public static Map<String, Integer> count(String inputStr) {
        Map<String, Integer> result = new HashMap<>();

        // edge case check
        if (inputStr == null || inputStr.isBlank()) {
            return result;
        }

        for (int i = 0; i < inputStr.length(); i++) {
            char ch = Character.toLowerCase(inputStr.charAt(i));

            if (!Character.isLetter(ch)) {
                continue;
            }

            if ("aeiou".indexOf(ch) != -1) {
                result.put("vowels", result.get("vowels") + 1);
            } else {
                result.put("consonants", result.get("consonants") + 1);
            }
        }
        return result;
    }
}