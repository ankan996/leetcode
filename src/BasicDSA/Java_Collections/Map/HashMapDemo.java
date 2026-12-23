package BasicDSA.Java_Collections.Map;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Akshit");
        map.put(2, "Ankan");
        map.put(3, "Shubham");

        System.out.println(map);

        String student = map.get(3);
        System.out.println(student);

        String s = map.get(69);
        System.out.println(s);

        System.out.println(map.containsKey(2));
        System.out.println(map.containsValue("Shubham"));

        Set<Integer> keys = map.keySet();
        for (int i : keys) {
            System.out.println(map.get(i));
        }

        Set<Map.Entry<Integer, String>> entries = map.entrySet();
        for (Map.Entry<Integer, String> entry : entries) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        for (Map.Entry<Integer, String> entry1 : map.entrySet()) {
            // convert to upper case
            entry1.setValue(entry1.getValue().toUpperCase());
        }

        System.out.println(map);

    }
}
