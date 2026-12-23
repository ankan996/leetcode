package BasicDSA.DSA_Practice;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        List<Integer> result = new ArrayList<>();
        result.add(1);
        result.add(2);
        result.add(3);

        /*System.out.println(result);
        System.out.println(result.size() - 1);
        System.out.println("Last element: " + result.get(2));*/

        System.out.println("Last element: " + result.get(result.size() - 1));

    }
}
