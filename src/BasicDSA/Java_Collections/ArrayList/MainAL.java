package BasicDSA.Java_Collections.ArrayList;

import java.lang.reflect.Field;
import java.util.ArrayList;

public class MainAL {
    public static void main(String[] args) throws NoSuchFieldException, IllegalAccessException {
        ArrayList<Integer> list = new ArrayList<>(11);
        list.add(1);
        list.add(1);list.add(1);list.add(7);list.add(1);list.add(1);list.add(1);list.add(1);list.add(1);list.add(1);
        list.add(1);

        int res = list.get(3);
        System.out.println(res);

        System.out.println(list.size()); // 11

        Field field = ArrayList.class.getDeclaredField("elementData");
        field.setAccessible(true);
        Object[] elementData = (Object[]) field.get(list);
        System.out.println("ArrayList capacity: " + elementData.length); // 11

        list.add(1);

        elementData = (Object[]) field.get(list);
        System.out.println("ArrayList capacity: " + elementData.length);

        list.remove(2);list.remove(2);list.remove(2);list.remove(2);list.remove(2);list.remove(2);list.remove(2);list.remove(2);

        elementData = (Object[]) field.get(list);
        System.out.println("ArrayList Capacity: " + elementData.length);

        list.trimToSize();

        elementData = (Object[]) field.get(list);
        System.out.println("ArrayList Capacity: " + elementData.length);

    }
}
