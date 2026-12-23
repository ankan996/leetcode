package BasicDSA.Coding;

public class PalindromeCheck {
    static void main() {
        String inputStr = "A man, a plan, a canal: Panama";
        boolean result = isPalindrome(inputStr);
        System.out.println(result);
    }

    public static boolean isPalindrome(String inputStr) {
        // edge case check
        if (inputStr == null || inputStr.isBlank()) return false;

        String cleaned = inputStr.replaceAll("[^A-Za-z0-9]", "").toLowerCase();

        int left = 0;
        int right = cleaned.length() - 1;

        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
