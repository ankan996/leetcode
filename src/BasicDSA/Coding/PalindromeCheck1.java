package BasicDSA.Coding;

public class PalindromeCheck1 {
    static void main() {
        String inputStr = "A man, a plan, a canal: Panama";
        boolean result = isPalindrome(inputStr);
        System.out.println(result);
    }

    public static boolean isPalindrome(String inputStr) {
        // edge case check
        if (inputStr == null || inputStr.isBlank()) {
            return false;
        }

        String cleanedStr =
                inputStr.replaceAll("[^A-Za-z0-9]", "").toLowerCase();

        int left = 0;
        int right = cleanedStr.length() - 1;

        while (left < right) {
            if (cleanedStr.charAt(left) != cleanedStr.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}