package BasicDSA.Coding;

public class GenericArrayPrinter {
    static void main() {
        Integer[] intArray = {1,2,3};
        String[] strArray = {"Apple", "Banana", "Cherry"};
        Double[] dblArray = {1.1, 2.2, 3.3};

        printArray(intArray);
        printArray(strArray);
        printArray(dblArray);

    }

    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
    }
}