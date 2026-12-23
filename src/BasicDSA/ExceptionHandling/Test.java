package BasicDSA.ExceptionHandling;

public class Test {
    static void main() {
        int[] numerators = {10, 200, 30, 40};
        int[] denominators = {1,2,0,4};

        for (int i = 0; i < numerators.length; i++) {
            System.out.println(divide(numerators[i], denominators[i]));
        }

        System.out.println("Good job :)");

    }

    public static int divide(int a, int b) {
        try {
            return a/b;
        } catch (ArithmeticException arithmeticException) {
            System.out.println(arithmeticException);
            return -1;
        }
    }
}
