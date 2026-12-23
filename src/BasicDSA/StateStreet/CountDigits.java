package BasicDSA.StateStreet;

public class CountDigits {
    public static void main(String[] args) {
        int count = countDigits(1234);
        System.out.println(count);
    }

    public static int countDigits(int n) {
        // get the absolute value
        int count = 0;
        while (n != 0) {
            count++;
            // chop the last digit from the given input
            n = n / 10;
        }
        return count;
    }
}
