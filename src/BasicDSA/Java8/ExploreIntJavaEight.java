package BasicDSA.Java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ExploreIntJavaEight {
    static void main() {
        List<Integer> arrayList = Arrays.asList(0, 10, 20, 5, 15, 25);
        System.out.println(arrayList);

        List<Integer> evenNumbers = arrayList.stream().filter(i -> (i % 2) == 0).collect(Collectors.toList());
        System.out.println(evenNumbers);

        List<Integer> oddNumbers = arrayList.stream().filter(i -> (i % 2) != 0).collect(Collectors.toList());
        System.out.println(oddNumbers);

        int sum = arrayList.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sum);

        int resultWithZero = arrayList.stream().reduce(1, (a,b) -> (a * b));
        System.out.println(resultWithZero);

        int resultWithOutZero = arrayList.stream().filter(n -> (n != 0)).reduce(1, (a,b) -> (a * b));
        System.out.println(resultWithOutZero);

        List<Integer> sortingASC = arrayList.stream().sorted(Comparator.naturalOrder()).toList();
        System.out.println("Ascending Order: " + sortingASC);

        List<Integer> sortingDESC = arrayList.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println("Decending Order: " + sortingDESC);

        Integer minValue = arrayList.stream().min(Integer::compareTo).orElseThrow(
                () -> new RuntimeException("List is empty.")
        );
        System.out.println(minValue);

        Integer maxValue = arrayList.stream().max(Integer::compareTo).orElseThrow(
                () -> new RuntimeException("List is empty.")
        );
        System.out.println(maxValue);

        Integer[] array = arrayList.toArray(Integer[]::new);
        for (Integer i : array) {
            System.out.print(i + " ");
        }
    }
}
