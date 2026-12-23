package BasicDSA.ExceptionHandling;

public class TestLevels {
    static void main() {
        try {
            level1();
        } catch (Exception e) {
            System.out.println(e);
        }

    }

    public static void level3() {
        int[] array = new int[5];
        array[5] = 10;
    }
    public static void level2() {
        level3();
    }
    public static void level1() {
        level2();
    }
}
