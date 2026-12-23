package BasicDSA.Coding;

public class CountDigits {
    static void main() {
        System.out.println(countDigits(1234));   // 4
        System.out.println(countDigits(9));      // 1
        System.out.println(countDigits(0));      // 1
        System.out.println(countDigits(-1234));  // 4
    }

    public static int countDigits(int n) {
        n = Math.abs(n);

        if (n == 0) {
            return 1;
        }
        int count = 0;
        while (n != 0) {
            count++;
            n = n / 10;
        }

        return count;

    }
}
