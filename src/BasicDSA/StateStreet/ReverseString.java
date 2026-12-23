package BasicDSA.StateStreet;

public class ReverseString {
    public static void main(String[] args) {
        String input = "Hello Ankan";
        String result = revString(input);
        System.out.println(result);
    }
    public static String revString(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("Invalid input !!!");
        }

        char[] ch = input.toCharArray();
        int start = 0;
        int end = input.length() - 1;

        while (start < end) {
            char temp = ch[start];
            ch[start] = ch[end];
            ch[end] = temp;
            start++;
            end--;
        }
        return new String(ch);

    }
}
