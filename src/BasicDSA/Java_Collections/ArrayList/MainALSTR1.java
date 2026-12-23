package BasicDSA.Java_Collections.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class MainALSTR1 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(1);
        list.add(2);
        list.add(3);

        /*list.remove(1);
        System.out.println(list);*/
        list.remove(Integer.valueOf(1));
        System.out.println(list);


        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Banana");
        fruits.add("Date");

        fruits.remove("Apple");
        System.out.println(fruits);

    }
}





