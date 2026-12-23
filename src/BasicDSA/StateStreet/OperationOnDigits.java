package BasicDSA.StateStreet;

public class OperationOnDigits {
    public static void main(String[] args) {
        String input = "1234+";
        char operation = input.replaceAll("[A-Za-z0-9]", "").charAt(0);
        int result = 0, number = 0;
        boolean isProduct = (operation == '*');
        if (isProduct) {
            result = 1;
        }
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (Character.isDigit(ch)) {
                number = Character.getNumericValue(ch);
                if (isProduct) {
                    result = result * number;
                } else {
                    result = result + number;
                }
            }
        }

        System.out.println(result);
    }
}
