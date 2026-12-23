package BasicDSA.DSA_String;

public class ValidPalindromeLC125 {
    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panama";
        boolean res = isPalindrome(s);
        System.out.println(res);

    }

    public static boolean isPalindrome(String s) {
        // edge case
        if (s == null || s.isEmpty()) return true;

        // convert to lower-case
        s = s.toLowerCase();

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            // skipping logic for non-alphanumeric characters: left + right
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }

            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            if (s.charAt(left) != s.charAt(right)) {
                // immediately return false: exit the loop
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
