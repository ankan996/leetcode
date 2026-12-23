package BasicDSA.Coding;

import java.util.Arrays;

public class AnagramCheck {
    static void main() {
        String s1 = "Listen";
        String s2 = "Silent";
        boolean result = isAnagram(s1, s2);
        System.out.println(result);
    }

    public static boolean isAnagram(String s1, String s2) {
        s1 = s1.replaceAll("[^A-Za-z]", "").toLowerCase();
        s2 = s2.replaceAll("[^A-Za-z]", "").toLowerCase();

        if (s1.length() != s2.length()) {
            return false;
        }

        int[] freq = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            freq[s1.charAt(i) - 'a']++;
            freq[s2.charAt(i) - 'a']--;
        }

        System.out.println(Arrays.toString(freq));

       for (int i = 0; i < freq.length; i++) {
           if (freq[i] != 0) {
               return false;
           }
       }
       return true;
    }
}
