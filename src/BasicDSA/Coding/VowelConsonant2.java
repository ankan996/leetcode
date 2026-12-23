package BasicDSA.Coding;

public class VowelConsonant2 {
    static void main() {
        Counts result = count("Hello World 123");
        System.out.println(
                "Vowels = " + result.vowels() +
                        ", Consonants = " + result.consonants()
        );
    }

    public record Counts(int vowels, int consonants) {}

    public static Counts count(String inputStr) {
        // edge case check
        if (inputStr == null || inputStr.isBlank()) {
            return new Counts(0, 0);
        }

        int vowels = 0, consonants = 0;

        for (int i = 0; i < inputStr.length(); i++) {
            char ch = Character.toLowerCase(inputStr.charAt(i));
            if (!(Character.isLetter(ch))) {
                continue;
            }
            if ("aeiou".indexOf(ch) != -1) {
                vowels++;
            } else {
                consonants++;
            }
        }

        return new Counts(vowels, consonants);

    }
}
