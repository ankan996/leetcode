package BasicDSA.Coding;

public class SumOfDigits {
    static void main() {
        System.out.println(sumOfDigits(1234));
        System.out.println(sumOfDigits(9));
        System.out.println(sumOfDigits(0));
        System.out.println(sumOfDigits(-1234));
    }

    public static int sumOfDigits(int n) {
        // handle the negatives
        n = Math.abs(n);
        int sum = 0;

        while (n != 0) {
            // take the last digit
            int digit = n % 10;
            // add that digit to the running sum
            sum = sum + digit;
            // chop that digit off
            n = n / 10;
        }

        return sum;
    }
}
