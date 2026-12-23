package BasicDSA.StateStreet;

public class ReverseInteger {
    public static void main(String[] args) {
        int number = 123;
        int result = getReversedNumber(number);
        System.out.println(result);
    }
    public static int getReversedNumber(int number) {
        int reverse = 0, lastDigit = 0;
        while (number != 0) {
            // get the last digit
            lastDigit = number % 10;

            // check the overflow conditions
            if (reverse > Integer.MAX_VALUE/10 && reverse < Integer.MIN_VALUE) {
                return 0;
            }
            reverse = (reverse * 10) + lastDigit;
        }
        return reverse;
    }
}