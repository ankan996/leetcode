package BasicDSA.Java_Collections.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class MainALItr {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        list.add(0,0);
        //list.add(1,5);

        System.out.println(list);

        List<Integer> list1 = List.of(4,5,6,7,8,9);

        // merging 2 list elements
        list.addAll(list1);
        System.out.println(list);
    }
}
