package BasicDSA.Java_Collections.ArrayList;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(1);
        list.add(5);
        list.add(80);

        //list.add (2, 50);

        list.set(2, 50);

        for (int x: list) {
            System.out.println(x);
        }























        //list.remove(1);
        /*System.out.println(list.get(2));
        System.out.println(list.size());

        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }

        System.out.println();

        for (int x : list) {
            System.out.println(x);
        }

        System.out.println();

        System.out.println(list.contains(5));
        System.out.println(list.contains(50));*/
    }
}
