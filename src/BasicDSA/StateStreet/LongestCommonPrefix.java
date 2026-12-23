package BasicDSA.StateStreet;

import java.util.Arrays;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        String[] input = {"flower","flow","flight"};
        String result = findLCP(input);
        System.out.println(result);
    }
    public static String findLCP(String[] input) {
        Arrays.sort(input);

        String s1 = input[0];
        String s2 = input[input.length - 1];
        int index = 0;

        while (index < s1.length() && index < s2.length()) {
            if (s1.charAt(index) == s2.charAt(index)) {
                index++;
            } else break;
        }
        return s1.substring(0, index);
    }
}
