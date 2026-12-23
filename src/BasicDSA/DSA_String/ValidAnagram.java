package BasicDSA.DSA_String;

public class ValidAnagram {
    public static void main(String[] args) {
        String s = "anagram";
        String t = "nagaram";
        boolean res = isAnagram(s, t);
        System.out.println(res);

    }

    public static boolean isAnagram(String s, String t) {

        // check for length
        if (s.length() != t.length()) return false;

        // initialize a count array to hold 26 alphabets
        int[] count = new int[26];

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        for (int c : count) {
            if (c != 0) return false;
        }

        return true;
    }
}
