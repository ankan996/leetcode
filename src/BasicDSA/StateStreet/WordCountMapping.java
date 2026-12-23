package BasicDSA.StateStreet;

import java.util.HashMap;
import java.util.Map;

public class WordCountMapping {
    public static void main(String[] args) {
        String inputStr = "This is a simple Java program to count words. This is simple.";
        Map<String, Integer> resultMap = new HashMap<>();
        String[] words = inputStr.trim().split(" ");
        for (String word : words) {
            if (!word.isEmpty()) {
                resultMap.put(word, resultMap.getOrDefault(word, 0) + 1);
            }
        }

        for (Map.Entry<String, Integer> entry : resultMap.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
}
