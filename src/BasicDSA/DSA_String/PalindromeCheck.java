package BasicDSA.DSA_String;

public class PalindromeCheck {
    public static void main(String[] args) {
        String s = "hannah";
        boolean res = isPalindrome(s);
        System.out.println(res);
    }
    public static boolean isPalindrome(String s) {
       // edge case
        if (s == null) return false;
        if (s.length() <= 1) return true;

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
