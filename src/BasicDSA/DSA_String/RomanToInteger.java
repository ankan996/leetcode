package BasicDSA.DSA_String;

import java.util.Map;
import java.util.HashMap;

public class RomanToInteger {
    public static void main(String[] args) {
        // store roman values
        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        String str = "MCMXCIV";

        int total = 0;

        // loop to iterate the input string for each character
        // and get the corresponding values from the map

        for (int i = 0; i < str.length(); i++) {
            int currentValue = map.get(str.charAt(i));
            // check if currentValue is lesser than the immediate next:
            // Yes - Substract || No - Add

            if (i < str.length() - 1 && currentValue < map.get(str.charAt(i + 1))) {
                total = total - currentValue;
            } else total = total + currentValue;
        }

        System.out.println(total);
    }
}
