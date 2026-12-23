package BasicDSA.DSA_String;

import java.util.*;

public class FrequencyCount {
    public static void main(String[] args) {
        String str = "tree";
        List<Character> res = frequencySort(str);
        System.out.println(res);
    }

    public static List<Character> frequencySort(String s) {
        List<Character> result = new ArrayList<>();
        // edge case
        if (s == null || s.length() <= 1) return result;

        // Step 1: Count Frequency: Use HashMap
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        // Step 2: create buckets (index = frequency): Bucket Sort approach
        // initialize an array of Lists
        List<Character>[] buckets = new List[s.length() + 1];
        // iterate the map to get all the keys one by one
        for (Character c : map.keySet()) {
            // get the frequency of c for each characters
            int freq = map.get(c);
            if (buckets[freq] == null) {
                // initialize an array list at that index
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(c);
        }

        // Step 3: read from highest frequency to lowest
        for (int freq = buckets.length - 1; freq >= 0; freq--) {
            if (buckets[freq] != null) {
                Collections.sort(buckets[freq]);
                // need to insert unique elements inside the List -> result: 1 time
                for (int i = 0; i < buckets[freq].size(); i++) {
                    result.add(buckets[freq].get(i));
                }
            }
        }
        return result;
    }
}