package BasicDSA.Java_Collections.Map;

import java.util.HashMap;

public class HashMapDemo1 {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(31, "Shubham");
        map.put(11, "Akshit");
        map.put(2, "Neha");
        map.put(2, "Mehul");

        boolean res = map.remove(31, "Nitin");
        System.out.println("Removed ? : " + res);

    }
}
