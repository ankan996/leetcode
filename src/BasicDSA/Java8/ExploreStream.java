/*package BasicDSA.Java8;

import Java8.Student;

import java.util.*;
import java.util.stream.Collectors;

public class ExploreStream {
    static void main() {
        List<Java8.Student> students = new ArrayList<>();
        students.add(new Java8.Student(1, "Ankan", 22, 85.5, List.of("Java", "Math", "Physics")));
        students.add(new Java8.Student(2, "Ravi", 20, 76.0, List.of("C++", "Math", "Data Structures")));
        students.add(new Java8.Student(3, "Suman", 20, 39.0, List.of("C++", "Math", "Data Structures")));
        students.add(new Java8.Student(4, "Priya", 23, 92.0, List.of("Algorithms", "Java", "Math")));
        students.add(new Java8.Student(5, "Vikram", 21, 65.0, List.of("Python", "Machine Learning")));
        students.add(new Java8.Student(6, "Kavita", 24, 88.5, List.of("Physics", "Chemistry", "Java")));

        List<Java8.Student> result = students.stream().filter(student -> student.getMarks() > 80).collect(Collectors.toList());
        System.out.println(result);

        List<String> caseConversion = students.stream().map(student -> student.getName().toUpperCase()).collect(Collectors.toList());
        System.out.println(caseConversion);

        Set<String> uniqueSubjects = students.stream().flatMap(student -> student.getSubjects().stream()).collect(Collectors.toSet());
        System.out.println(uniqueSubjects);

        List<Java8.Student> sortedDESC = students.stream().sorted(Comparator.comparingDouble(Java8.Student::getMarks).reversed()).toList();
        System.out.println(sortedDESC);

        List<Java8.Student> javaStudents = students.stream().filter(student -> student.getSubjects().contains("Java")).collect(Collectors.toList());
        System.out.println(javaStudents);

        Double averageMarks = students.stream().collect(Collectors.averagingDouble(Java8.Student::getMarks));
        System.out.println(averageMarks);

        Java8.Student topperStudent = students.stream().max(Comparator.comparingDouble(Java8.Student::getMarks)).orElse(null);
        System.out.println(topperStudent);

        System.out.println("-----------------------------------------------------------------");

        Map<Integer, List<Java8.Student>> groupedByAge = students.stream().collect(Collectors.groupingBy(Java8.Student::getAge));
        System.out.println(groupedByAge);

        boolean lowScoringStudentsExists = students.stream().anyMatch(student -> student.getMarks() < 70);
        System.out.println(lowScoringStudentsExists);

        List<String> lowScoringStudentNames = students.stream().filter(student -> student.getMarks() < 70)
                .map(Java8.Student::getName).toList();
        System.out.println(lowScoringStudentNames);

        List<Java8.Student> top3Students = students.stream().sorted(Comparator.comparingDouble(Java8.Student::getMarks).reversed()).limit(3).toList();
        System.out.println(top3Students);

        List<Java8.Student> skipTop2Students = students.stream().sorted(Comparator.comparingDouble(Java8.Student::getMarks).reversed()).skip(2).toList();
        System.out.println(skipTop2Students);

        List<String> studentNames = students.stream().filter(student -> student.getAge() > 22).map(Java8.Student::getName)
                .toList();
        System.out.println(studentNames);

        boolean allPassed = students.stream().allMatch(student -> student.getMarks() >= 40);
        System.out.println(allPassed);

        boolean noneFailed = students.stream().noneMatch(student -> student.getMarks() < 40);
        System.out.println(noneFailed);

        long javaStudentsCount = students.stream().filter(student -> student.getSubjects().contains("Java")).count();
        System.out.println(javaStudentsCount);
    }
}*/
