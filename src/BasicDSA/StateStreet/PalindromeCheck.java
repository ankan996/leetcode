package BasicDSA.StateStreet;

public class PalindromeCheck {
    public static void main(String[] args) {
        String inputStr = "A man, a plan, a canal: Panama";
        boolean result = isPalindrome(inputStr);
        System.out.println(result);
    }

    public static boolean isPalindrome(String inputStr) {
        // edge case check
        if (inputStr == null) return false;
        String cleanedString =
                inputStr.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        int left = 0;
        int right = cleanedString.length() - 1;

        while (left < right) {
            if (cleanedString.charAt(left) != cleanedString.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}