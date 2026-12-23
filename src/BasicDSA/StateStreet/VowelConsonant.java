package BasicDSA.StateStreet;

public class VowelConsonant {
    public static void main(String[] args) {
        String inputStr = "Hello World 123";
        vowelConsonantCount(inputStr);
    }
    public static void vowelConsonantCount(String inputStr) {
        if (inputStr == null || inputStr.isEmpty())  {
            System.out.println("Invalid input !!!");
        }
        int vowelCount = 0, consonantCount = 0;
        String cleanedString = inputStr.replaceAll("[^A-Za-z]","").toLowerCase();
        for (int i = 0; i < cleanedString.length(); i++) {
            char ch = cleanedString.charAt(i);
            if ("aeiou".indexOf(ch) != -1) {
                vowelCount++;
            } else {
                consonantCount++;
            }
        }

        System.out.println("Vowels = " + vowelCount + " and " + "Consonants = " + consonantCount);
    }
}
