package BasicDSA.Coding;

public class VowelConsonantTest {
    static void main() {
        String inputStr = "Hello World 123";
        vowelConsonantCount(inputStr);
    }

    public static void vowelConsonantCount(String inputStr) {
        // edge case check
        if (inputStr == null || inputStr.isBlank()) {
            System.out.println("Invalid input !!!");
        }

        String cleanedStr =
                inputStr.replaceAll("[^A-Za-z]", "").toLowerCase();

        int vowels = 0;
        int consonants = 0;

        for (int i = 0; i < cleanedStr.length(); i++) {
            char ch = cleanedStr.charAt(i);
            if ("aeiou".indexOf(ch) != -1) {
                vowels++;
            } else {
                consonants++;
            }
        }

        System.out.println("Vowels = " + vowels
        + ", Consonants = " + consonants
        );

    }
}
