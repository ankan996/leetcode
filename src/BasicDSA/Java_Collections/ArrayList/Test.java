package BasicDSA.Java_Collections.ArrayList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Test {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();

        list.add(2);
        list.add(1);
        list.add(3);
        // convert list to array

        /*Integer[] arr = list.toArray(new Integer[0]);
        System.out.println(Arrays.toString(arr));*/

        Collections.sort(list);
        System.out.println(list);


    }
}
