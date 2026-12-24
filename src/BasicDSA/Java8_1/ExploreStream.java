/*package BasicDSA.Java8_1;

import Java8_1.Student;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class ExploreStream {
    public static void main(String[] args) {
        List<Java8_1.Student> students = new ArrayList<>();

        students.add(new Java8_1.Student(1, "Ankan", 22, 85.5, List.of("Java", "Math", "Physics")));
        students.add(new Java8_1.Student(2, "Ravi", 20, 76.0, List.of("C++", "Math", "Data Structures")));
        students.add(new Java8_1.Student(3, "Suman", 20, 39.0, List.of("C++", "Math", "Data Structures")));
        students.add(new Java8_1.Student(4, "Priya", 23, 92.0, List.of("Algorithms", "Java", "Math")));
        students.add(new Java8_1.Student(5, "Vikram", 21, 65.0, List.of("Python", "Machine Learning")));
        students.add(new Java8_1.Student(6, "Kavita", 24, 88.5, List.of("Physics", "Chemistry", "Java")));
        students.add(new Java8_1.Student(7, "Rohan", 22, 92.0, List.of("Java", "Spring", "Math")));


        // ==================== Filter / Map / FlatMap / Distinct ====================

// 1. Filter: Students with marks > 80
        List<Java8_1.Student> result = students.stream().filter(student -> student.getMarks() > 80).toList();
        System.out.println(result);

// 2. Filter: Only Student names whose age > 22
        List<Java8_1.Student> youngStudents = students.stream().filter(student -> student.getAge() > 22).toList();
        System.out.println(youngStudents);

// 3. Filter: Students who are having Java in curriculum
        List<Java8_1.Student> javaStudents = students.stream().filter(student -> student.getSubjects().contains("Java")).toList();
        System.out.println(javaStudents);

        List<String> javaStudentNames = students.stream().filter(student -> student.getSubjects().contains("Java"))
                .map(Java8_1.Student::getName).toList();
        System.out.println("Names of Java students - " + javaStudentNames);

// 4. Map: Convert student names to uppercase
        List<String> caseConversion = students.stream().map(student -> student.getName().toUpperCase()).toList();
        System.out.println(caseConversion);

// 5. FlatMap: Extract all subjects and remove duplicates
        Set<String> uniqueSubjects = students.stream()
                .flatMap(student -> student.getSubjects().stream())
                .collect(Collectors.toSet());
        System.out.println(uniqueSubjects);

        // 5a. FlatMap + Distinct + Sorted: Unique subjects as a List in alphabetical order
        List<String> sortedUniqueSubjects = students.stream()
                        .flatMap(student -> student.getSubjects().stream())
                                .sorted(Comparator.naturalOrder())
                                        .distinct()
                                                .toList();

        System.out.println("--------- 5a ---------");
        System.out.println(sortedUniqueSubjects);
        System.out.println("--------- 5a ---------");

        // 5b. Filter + FlatMap: Unique subjects of only those students with marks > 80
        List<String> uniqueSubjectsTopStudents = students.stream()
                .filter(student -> student.getMarks() > 80)
                .flatMap(student -> student.getSubjects().stream())
                .distinct()
                .toList();

        System.out.println("--------- 5b ---------");
        System.out.println(uniqueSubjectsTopStudents);
        System.out.println("--------- 5b ---------");

        // 5c. FlatMap to pairs: Every "name - subject" combination (e.g. "Ankan - Java")
        List<String> nameSubjectPairs = students.stream()
                .flatMap(student -> student.getSubjects().stream()
                .map(subject -> student.getName() + " - " + subject))
                        .toList();

        System.out.println("--------- 5c ---------");
        System.out.println(nameSubjectPairs);
        System.out.println("--------- 5c ---------");

// 6. Distinct: Unique marks among all students
        List<Double> uniqueMarks = students.stream()
                //.map(student -> student.getMarks())
                .map(Java8_1.Student::getMarks)
                .distinct()
                .toList();

        System.out.println("Unique Marks - " + uniqueMarks);
// ==================== Sorted / Limit / Skip ====================

// 7. Sorted: Sort students by marks in descending order
        List<Java8_1.Student> sortedDESC = students.stream()
                .sorted(
                        Comparator.comparingDouble(Java8_1.Student::getMarks)
                                .reversed()
                ).toList();


        System.out.println(sortedDESC);

// 8. ThenComparing: Sort by age ascending, then marks descending within same age
        List<Java8_1.Student> sortedByAgeThenMarks = students.stream()
                .sorted(
                        Comparator.comparingInt(Java8_1.Student::getAge)
                                .thenComparing(
                                        Comparator.comparingDouble(Java8_1.Student::getMarks)
                                                .reversed()
                                )
                ).toList();

        System.out.println(sortedByAgeThenMarks);

// 9. Sorted: Find the student with the highest marks
        Java8_1.Student topperStudent = students.stream()
                .max(Comparator.comparingDouble(Java8_1.Student::getMarks))
                .orElse(null);

        System.out.println("Topper Student - " + topperStudent);

// 10. Limit: Get top 3 students by marks
        List<Java8_1.Student> top3Students = students.stream()
                .sorted(
                        Comparator.comparingDouble(Java8_1.Student::getMarks)
                                .reversed()
                ).limit(3).toList();

        System.out.println("----- 10 -----");
        System.out.println(top3Students);
        System.out.println("----- 10 -----");

// 11. Skip: Skip the top 2 students by marks
        List<Java8_1.Student> skipTop2Students = students.stream()
                .sorted(
                        Comparator.comparingDouble(Java8_1.Student::getMarks)
                                .reversed()
                ).skip(2).toList();

        System.out.println("----- 11 -----");
        System.out.println(skipTop2Students);
        System.out.println("----- 11 -----");

        // 12. Skip + FindFirst: Find the student with the second-highest marks (de-dedup -> logic applied)

        // Step - 1 : Find the 2nd highest marks
        Double secondHighestMarks = students.stream()
                        .map(Java8_1.Student::getMarks)
                                .sorted(Comparator.reverseOrder())
                                        .distinct()
                                                .skip(1)
                                                        .findFirst()
                                                                .orElseThrow(() -> new IllegalStateException("No second highest marks found !!!"));

        System.out.println(secondHighestMarks);

        // Step - 2 : Find the student who has scored the 2nd highest marks
        Java8_1.Student secondTopperStudent = students.stream()
                .filter(student -> student.getMarks() == secondHighestMarks)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No students were found !!!"));

        System.out.println(secondTopperStudent);

// ==================== Match / Find / Count ====================

// 12. AnyMatch: Check if any student has marks < 70
        boolean anyMatchLessThan70 = students.stream()
                .anyMatch(student -> student.getMarks() < 70);

        System.out.println("anyMatchLessThan70 - " + anyMatchLessThan70);

// 13. AllMatch: Check if ALL students passed (marks >= 40)
        boolean ifAllStudentsPassed = students.stream()
                .allMatch(student -> student.getMarks() >= 40);

        System.out.println("Did all students pass ? Ans - " + ifAllStudentsPassed);

// 14. NoneMatch: Check if NO student failed (marks < 40)
        boolean ifNoStudentsFailed = students.stream()
                .noneMatch(student -> student.getMarks() < 40);

        System.out.println("Any students passed? " + ifNoStudentsFailed);

// 15. FindFirst: First student who has Java in curriculum
        Java8_1.Student firstJavaStudent = students.stream()
                .filter(student -> student.getSubjects().contains("Java"))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Not found !!!"));

        System.out.println(firstJavaStudent);

// 16. Count: Number of students with Java in curriculum
        long javaStudentCount = students.stream()
                .filter(student -> student.getSubjects().contains("Java"))
                .count();
        System.out.println("Java student counts - " + javaStudentCount);

        // 18. Optional: Find a student named "Rahul" (does not exist) and handle the empty result

        Optional<Java8_1.Student> rahul = students.stream()
                .filter(student -> student.getName().equals("Rahul"))
                .findFirst();


        // code to handle the result

       rahul.ifPresentOrElse(
               student -> System.out.println("Found - " + student),
               () -> System.out.println("Not found")
       );

// ==================== Numeric results ====================

// 17. Average: Find the average marks
        Double averageMarks = students.stream()
                .collect(Collectors.averagingDouble(Java8_1.Student::getMarks));

        System.out.println("Average marks - " + averageMarks);

// 18. SummaryStatistics: Min, Max, Average, Sum, Count of marks in one pass
        DoubleSummaryStatistics statistics = students.stream()
                .mapToDouble(Java8_1.Student::getMarks).summaryStatistics();

        System.out.println(statistics);

        // 21. Reduce: Total marks of all students

        double totalMarks = students.stream()
                .map(Java8_1.Student::getMarks)
                .reduce(0.0, (a, b) -> (a + b));
        System.out.println(totalMarks);

        // 22. Min: Find the youngest student using min() with a Comparator

        int minAge = students.stream()
                .min(Comparator.comparingInt(Java8_1.Student::getAge))
                .orElseThrow()
                .getAge();

        List<Java8_1.Student> youngestStudents = students.stream()
                .filter(student -> student.getAge() == minAge)
                .toList();

        System.out.println(youngestStudents);
// ==================== Collectors ====================

// 19. Joining: Combine all student names into a single String

// 20. ToMap: Map of student id to student name

// 21. GroupingBy: Students grouped by age
        Map<Integer, List<Java8_1.Student>> studentsByAge = students.stream()
                        .collect(Collectors.groupingBy(Java8_1.Student::getAge));
        System.out.println("-----------------------");
        System.out.println(studentsByAge);
        System.out.println("-----------------------");

// 22. GroupingBy + Counting: Count of students per age
        Map<Integer, Long> countByAge = students.stream()
                .collect(
                        Collectors.groupingBy(
                            Java8_1.Student::getAge,
                            Collectors.counting())
                );

        System.out.println(countByAge);

// 23. GroupingBy + Mapping: Names of students grouped by age
        Map<Integer, List<String>> namesByAge = students.stream()
                .collect(
                        Collectors.groupingBy(
                            Java8_1.Student::getAge,
                            Collectors.mapping(Java8_1.Student::getName, Collectors.toList())
                ));

        System.out.println(namesByAge);
// 24. PartitioningBy: Split students into pass/fail groups (marks >= 40)
    }
}*/
