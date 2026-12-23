package BasicDSA.DSA.RoughWork;

public class ReverseWords {
    static void main() {
        String input = "the sky is blue"; // blue is sky the
        String result = reverseWords(input);
        System.out.println(result);

    }

    public static String reverseWords(String s) {
        if (s == null || s.isEmpty()) {
            return "Invalid Input.";
        }

        String[] words = s.trim().split("\\s+");

        return s;
    }
}
