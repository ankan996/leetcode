package BasicDSA.Coding;

public class ReverseInteger {
    static void main() {
        System.out.println(reverse(1234));   // 4321
        System.out.println(reverse(9));      // 9
        System.out.println(reverse(1200));   // 21
        System.out.println(reverse(0));      // 0
    }

    public static int reverse(int n) {
        int reversed = 0;
        while (n != 0) {
            // get the last digit
            int digit = n % 10;
            // overflow check
            if (reversed > (Integer.MAX_VALUE/10) || reversed < (Integer.MIN_VALUE)/10) {
                return 0;
            }

            reversed = reversed * 10 + digit;
            n = n / 10;
        }

        return reversed;
    }
}
