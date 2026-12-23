package BasicDSA.DSA.RoughWork;

import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

public class FindDuplicatesChar {
    public static void main(String[] args) {
        List<Character> duplicateCharacters = getDuplicateChars("Ankan");
        System.out.println(duplicateCharacters);
    }

    public static List<Character> getDuplicateChars(String s) {

        if (s == null || s.isEmpty()) {
            return List.of();
        }

        Map<Character, Integer> counts = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            // pick one character, convert it to lower case and place it inside the map object
            char ch = Character.toLowerCase(s.charAt(i));
            counts.put(ch, counts.getOrDefault(ch, 0) + 1);
        }

        List<Character> duplicateChars = new ArrayList<>();

        // iterate the map and capture the keys where the value appeared more than once
        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > 1) {
                duplicateChars.add(entry.getKey());
            }
        }

        return duplicateChars;



    }
}
