package BasicDSA.StateStreet;

public class ReverseWordInPlace {
    public static void main(String[] args) {
        String input = "Hello Ankan";
        String result = revWords(input);
        System.out.println(result);
    }
    public static String revWords(String input) {
        if (input == null || input.isEmpty()) {
            return "Invalid Input !!!";
        }

        StringBuilder result = new StringBuilder();
        String[] words = input.split(" ");
        for (String word : words) {
            if (!word.isEmpty()) {
                char[] ch = word.toCharArray();
                int start = 0;
                int end = ch.length - 1;
                while (start < end) {
                    char temp = ch[start];
                    ch[start] = ch[end];
                    ch[end] = temp;
                    start++;
                    end--;
                }
                result.append(new String(ch)).append(" ");
            }
        }

        return new String(result);
    }
}
