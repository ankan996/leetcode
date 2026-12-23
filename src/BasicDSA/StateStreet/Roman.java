package BasicDSA.StateStreet;

import java.util.Map;

public class Roman {
    public static void main(String[] args) {
        Map<Character, Integer> romanMap = Map.of('I', 1, 'V', 5, 'X', 10,
                'L', 50, 'C', 100, 'D', 500,
                'M', 1000);

        String s = "MMXXV";
        int total = 0, currentValue = 0;
        for (int i = 0; i < s.length(); i++) {
            // get the current value from roman map
            currentValue = romanMap.get(s.charAt(i));
            if (i < (s.length() - 1) && currentValue < romanMap.get(s.charAt(i + 1))) {
                total = total - currentValue;
            } else {
                total = total + currentValue;
            }
        }

        System.out.println(total);
    }
}
